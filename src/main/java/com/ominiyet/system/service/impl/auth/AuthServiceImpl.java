package com.ominiyet.system.service.impl.auth;

import com.ominiyet.system.dto.request.*;
import com.ominiyet.system.dto.response.AuthTokenResponse;
import com.ominiyet.system.dto.response.OtpSentResponse;
import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.entity.auth.UserRole;
import com.ominiyet.system.entity.auth.UserSession;
import com.ominiyet.system.enums.auth.AuthProvider;
import com.ominiyet.system.enums.auth.TokenType;
import com.ominiyet.system.enums.core.AuditAction;
import com.ominiyet.system.exceptions.*;
import com.ominiyet.system.repository.auth.RoleRepository;
import com.ominiyet.system.repository.auth.UserRepository;
import com.ominiyet.system.repository.auth.UserSessionRepository;
import com.ominiyet.system.service.auth.AuthService;
import com.ominiyet.system.service.auth.OtpService;
import com.ominiyet.system.service.core.AuditService;
import com.ominiyet.system.util.JwtUtil;
import com.ominiyet.system.util.PhoneUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    // Default roles assigned to newly activated users
    private static final List<String> DEFAULT_SIGNUP_ROLES = List.of("USER");

    @Value("${app.auth.max-failed-login-attempts:5}")
    private int maxFailedAttempts;

    @Value("${app.notify.enabled:false}")
    private boolean notifyEnabled;

    @Value("${app.auth.lock-duration-minutes:30}")
    private int lockDurationMinutes;

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserSessionRepository sessionRepository;
    private final OtpService otpService;
    private final AuditService auditService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final PhoneUtil phoneUtil;

    // ─────────────────────────────────────────────────────────────────────────
    // 1. EMAIL SIGNUP
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public OtpSentResponse emailSignup(EmailSignupRequest req, HttpServletRequest httpReq) {
        String email = req.email().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new AccountExistsException("An account with this email already exists.");
        }

        User user = User.builder()
                .firstName(req.firstName().trim())
                .lastName(req.lastName().trim())
                .email(email)
                .passwordHash(passwordEncoder.encode(req.password()))
                .authProvider(AuthProvider.EMAIL_PASSWORD)
                .emailVerified(false)
                .isActive(false)
                .build();

        user = userRepository.save(user);

        otpService.issueEmailOtp(user, TokenType.EMAIL_VERIFICATION_OTP, getIp(httpReq));
        auditService.log(user, AuditAction.ACCOUNT_CREATED, "Email signup initiated", httpReq);

        return new OtpSentResponse(
                "A 6-digit verification code has been sent to your email.",
                OtpService.maskEmail(email),
                300
        );
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 2. PHONE SIGNUP → Send OTP
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public OtpSentResponse phoneSignup(PhoneSignupRequest req, HttpServletRequest httpReq) {
        PhoneUtil.ParsedPhone parsed = parsePhone(req.dialCode(), req.phone(), req.isoCode());
        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        if (userRepository.existsByContactNumberAndDialCode(localNumber, callingCode)) {
            throw new ConflictException("An account with this phone number already exists.");
        }

        User user = User.builder()
                .firstName(req.firstName().trim())
                .lastName(req.lastName().trim())
                .contactNumber(localNumber)
                .dialCode(callingCode)
                .countryCode(parsed.countryCode())
                .authProvider(AuthProvider.CONTACT_OTP)
                .contactVerified(false)
                .isActive(false)
                .build();

        user = userRepository.save(user);

        String rawCode = otpService.issuePhoneOtp(user, TokenType.PHONE_SIGNUP_OTP, getIp(httpReq));
        auditService.log(user, AuditAction.ACCOUNT_CREATED, "Phone signup initiated", httpReq);

        return new OtpSentResponse(
                "A 6-digit verification code has been sent to your phone.",
                PhoneUtil.mask(parsed.e164()),
                300,
                notifyEnabled ? null : rawCode
        );
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 3. PHONE SIGNUP → Verify OTP & complete registration
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional(noRollbackFor = {AuthException.class, OtpExpiredException.class})
    public AuthTokenResponse verifyPhoneSignupOtp(VerifyPhoneOtpRequest req,
                                                  HttpServletRequest httpReq) {
        PhoneUtil.ParsedPhone parsed = parsePhone(req.dialCode(), req.phone(), req.isoCode());
        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        User user = userRepository.findByContactNumberAndDialCode(localNumber, callingCode)
                .orElseThrow(() -> new NotFoundException(
                        "No pending registration found for this phone."));

        if (user.isContactVerified() && user.isActive()) {
            throw new AuthException("Phone already verified. Please log in.");
        }

        otpService.verifyOtp(user, TokenType.PHONE_SIGNUP_OTP, req.otp());

        user.setContactVerified(true);
        user.setActive(true);
        assignDefaultRoles(user);
        user = userRepository.save(user);

        auditService.log(user, AuditAction.OTP_VERIFIED, "Phone signup OTP verified", httpReq);

        return buildAndPersistSession(user, AuthProvider.CONTACT_OTP, httpReq);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 3b. PHONE SIGNUP → Resend OTP
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public OtpSentResponse resendPhoneSignupOtp(PhoneLoginRequest req,
                                                HttpServletRequest httpReq) {
        PhoneUtil.ParsedPhone parsed = parsePhone(req.dialCode(), req.phone(), req.isoCode());
        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        User user = userRepository.findByContactNumberAndDialCode(localNumber, callingCode)
                .orElseThrow(() -> new NotFoundException(
                        "No pending registration found for this phone."));

        if (user.isContactVerified() && user.isActive()) {
            throw new AuthException("Phone already verified. Please log in.");
        }

        String rawCode = otpService.issuePhoneOtp(user, TokenType.PHONE_SIGNUP_OTP, getIp(httpReq));

        return new OtpSentResponse(
                "A new verification code has been sent to your phone.",
                PhoneUtil.mask(parsed.e164()),
                300,
                notifyEnabled ? null : rawCode
        );
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 4. EMAIL LOGIN
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional(noRollbackFor = {AuthException.class, AccountLockedException.class, UnverifiedAccountException.class})
    public AuthTokenResponse emailLogin(EmailLoginRequest req, HttpServletRequest httpReq) {
        String email = req.email().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AuthException("Invalid email or password."));

        if (user.isDeleted()) {
            throw new AuthException("This account has been deleted.");
        }
        if (user.isLocked()) {
            throw new AccountLockedException("Account is temporarily locked. Please try again later.");
        }

        if (user.getPasswordHash() == null ||
                !passwordEncoder.matches(req.password(), user.getPasswordHash())) {
            user.incrementFailedAttempts(maxFailedAttempts, lockDurationMinutes);
            userRepository.save(user);
            if (user.isLocked()) {
                auditService.log(user, AuditAction.LOGIN_LOCKED,
                        "Account locked after too many failed attempts", httpReq);
                throw new AccountLockedException(
                        "Too many failed attempts. Account locked for " +
                                lockDurationMinutes + " minutes.");
            }
            auditService.log(user, AuditAction.LOGIN_FAILED, "Invalid password", httpReq);
            throw new AuthException("Invalid email or password.");
        }

        if (!user.isActive()) {
            if (user.getAuthProvider() == AuthProvider.EMAIL_PASSWORD && !user.isEmailVerified()) {
                otpService.issueEmailOtp(user, TokenType.EMAIL_VERIFICATION_OTP, getIp(httpReq));
                throw new UnverifiedAccountException("Email not verified. A new verification code has been sent to your email.");
            }
            throw new AuthException("Account is not yet activated. Please verify your email or phone.");
        }

        user.resetFailedAttempts();
        user.setLastLoginAt(LocalDateTime.now());
        user.setLastLoginIp(getIp(httpReq));
        userRepository.save(user);
        auditService.log(user, AuditAction.LOGIN_SUCCESS, "Email login successful", httpReq);

        return buildAndPersistSession(user, AuthProvider.EMAIL_PASSWORD, httpReq);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 5. PHONE LOGIN → Send OTP
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public OtpSentResponse sendLoginOtp(PhoneLoginRequest req, HttpServletRequest httpReq) {
        PhoneUtil.ParsedPhone parsed = parsePhone(req.dialCode(), req.phone(), req.isoCode());
        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        User user = userRepository.findByContactNumberAndDialCode(localNumber, callingCode)
                .orElseThrow(() -> new NotFoundException(
                        "No account found for this phone number. Please sign up first."));

        checkAccountStatus(user);
        String rawCode = otpService.issuePhoneOtp(user, TokenType.CONTACT_LOGIN_OTP, getIp(httpReq));
        auditService.log(user, AuditAction.OTP_REQUESTED, "Phone login OTP requested", httpReq);

        return new OtpSentResponse(
                "A 6-digit login code has been sent to your phone.",
                PhoneUtil.mask(parsed.e164()),
                300,
                notifyEnabled ? null : rawCode
        );
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 6. PHONE LOGIN → Verify OTP
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional(noRollbackFor = {AuthException.class, OtpExpiredException.class})
    public AuthTokenResponse verifyLoginOtp(VerifyPhoneOtpRequest req,
                                            HttpServletRequest httpReq) {
        PhoneUtil.ParsedPhone parsed = parsePhone(req.dialCode(), req.phone(), req.isoCode());
        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        User user = userRepository.findByContactNumberAndDialCode(localNumber, callingCode)
                .orElseThrow(() -> new NotFoundException("Account not found."));

        checkAccountStatus(user);
        otpService.verifyOtp(user, TokenType.CONTACT_LOGIN_OTP, req.otp());

        user.setLastLoginAt(LocalDateTime.now());
        user.setLastLoginIp(getIp(httpReq));
        userRepository.save(user);
        auditService.log(user, AuditAction.LOGIN_SUCCESS, "Phone OTP login successful", httpReq);

        return buildAndPersistSession(user, AuthProvider.CONTACT_OTP, httpReq);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 7. EMAIL VERIFICATION
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional(noRollbackFor = {AuthException.class, OtpExpiredException.class})
    public AuthTokenResponse verifyEmail(VerifyEmailRequest req, HttpServletRequest httpReq) {
        String email = req.email().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("No account found for this email."));

        if (user.isEmailVerified()) {
            throw new AuthException("Email is already verified.");
        }

        otpService.verifyOtp(user, TokenType.EMAIL_VERIFICATION_OTP, req.otp());

        user.setEmailVerified(true);
        user.setActive(true);
        assignDefaultRoles(user);
        user = userRepository.save(user);

        auditService.log(user, AuditAction.EMAIL_VERIFIED, "Email verified successfully", httpReq);

        return buildAndPersistSession(user, AuthProvider.EMAIL_PASSWORD, httpReq);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 8. EMAIL VERIFICATION → Resend
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public OtpSentResponse resendEmailVerification(ResendOrRequestByEmailRequest req,
                                                   HttpServletRequest httpReq) {
        String email = req.email().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("No account found for this email."));

        if (user.isEmailVerified()) {
            throw new AuthException("Email is already verified.");
        }

        otpService.issueEmailOtp(user, TokenType.EMAIL_VERIFICATION_OTP, getIp(httpReq));

        return new OtpSentResponse(
                "A new verification code has been sent to your email.",
                OtpService.maskEmail(email),
                300
        );
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 9. FORGOT PASSWORD → Request Code
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public OtpSentResponse forgotPassword(ResendOrRequestByEmailRequest req,
                                          HttpServletRequest httpReq) {
        String email = req.email().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("No account found for this email."));

        if (user.getAuthProvider() != AuthProvider.EMAIL_PASSWORD) {
            throw new AuthException(
                    "This account uses phone-based login. Password reset is not available.");
        }

        otpService.issueEmailOtp(user, TokenType.PASSWORD_RESET_OTP, getIp(httpReq));
        auditService.log(user, AuditAction.PASSWORD_RESET_REQUESTED,
                "Password reset code requested", httpReq);

        return new OtpSentResponse(
                "A 6-digit password reset code has been sent to your email. It expires in 10 minutes.",
                OtpService.maskEmail(email),
                600
        );
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 10. FORGOT PASSWORD → Resend
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public OtpSentResponse resendForgotPassword(ResendOrRequestByEmailRequest req,
                                                HttpServletRequest httpReq) {
        return forgotPassword(req, httpReq);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 11. RESET PASSWORD
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public void resetPassword(ResetPasswordRequest req, HttpServletRequest httpReq) {
        String email = req.email().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("No account found for this email."));

        otpService.verifyOtp(user, TokenType.PASSWORD_RESET_OTP, req.code());

        user.setPasswordHash(passwordEncoder.encode(req.password()));
        user.resetFailedAttempts();
        userRepository.save(user);
        auditService.log(user, AuditAction.PASSWORD_RESET_COMPLETED,
                "Password reset completed", httpReq);

        log.info("Password reset for user {}", user.getId());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 12. REFRESH TOKENS
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public AuthTokenResponse refreshTokens(RefreshTokenRequest req,
                                           HttpServletRequest httpReq) {
        String tokenHash = jwtUtil.hashRefreshToken(req.refreshToken());

        UserSession session = sessionRepository.findByRefreshTokenHash(tokenHash)
                .orElseThrow(() -> new AuthException("Invalid or expired refresh token."));

        if (!session.isActive()) {
            if (session.isRevoked()) {
                log.warn("Refresh token reuse detected for user {}. Revoking all sessions.",
                        session.getUser().getId());
                sessionRepository.revokeAllByUser(session.getUser(), LocalDateTime.now());
                throw new AuthException(
                        "Refresh token has already been used. All sessions revoked for security. " +
                                "Please log in again.");
            }
            throw new AuthException("Refresh token has expired. Please log in again.");
        }

        User user = session.getUser();
        checkAccountStatus(user);

        // Revoke the consumed session
        session.revoke("TOKEN_ROTATED");
        sessionRepository.save(session);

        return buildAndPersistSession(user, session.getAuthProvider(), httpReq);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 13. LOGOUT (single device)
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public void logout(RefreshTokenRequest req, HttpServletRequest httpReq) {
        String tokenHash = jwtUtil.hashRefreshToken(req.refreshToken());

        sessionRepository.findByRefreshTokenHash(tokenHash).ifPresent(session -> {
            if (!session.isRevoked()) {
                session.revoke("LOGOUT");
                sessionRepository.save(session);
                auditService.log(session.getUser(), AuditAction.LOGOUT,
                        "User logged out", session.getId(), httpReq);
                log.info("Session {} revoked (logout) for user {}",
                        session.getId(), session.getUser().getId());
            }
        });
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 14. LOGOUT ALL DEVICES
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public void logoutAll(UUID userId, HttpServletRequest httpReq) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found."));

        sessionRepository.revokeAllByUser(user, LocalDateTime.now());
        auditService.log(user, AuditAction.ALL_SESSIONS_REVOKED, "All sessions revoked", httpReq);
        log.info("All sessions revoked for user {}", userId);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Private helpers
    // ─────────────────────────────────────────────────────────────────────────

    private AuthTokenResponse buildAndPersistSession(User user,
                                                     AuthProvider provider,
                                                     HttpServletRequest httpReq) {

        // ── Single-session enforcement (skip HOST/ADMIN users) ───────────────
        boolean isHostOrAdmin = user.getUserRoles().stream()
                .filter(ur -> !ur.isExpired())
                .anyMatch(ur -> "HOST".equalsIgnoreCase(ur.getRole().getName()) ||
                                "ADMIN".equalsIgnoreCase(ur.getRole().getName()));

        if (!isHostOrAdmin) {
            sessionRepository.revokeAllByUserWithReason(
                    user, LocalDateTime.now(), "SESSION_REPLACED");
        }

        // ── Create new session ───────────────────────────────────────────────
        String rawRefreshToken = jwtUtil.generateRawRefreshToken();
        String hashedRefreshToken = jwtUtil.hashRefreshToken(rawRefreshToken);

        String ip = getIp(httpReq);
        String userAgent = httpReq.getHeader("User-Agent");

        UserSession session = UserSession.builder()
                .user(user)
                .refreshTokenHash(hashedRefreshToken)
                .authProvider(provider)
                .expiresAt(LocalDateTime.now().plusNanos(
                        jwtUtil.getRefreshTokenExpiryMs() * 1_000_000L))
                .ipAddress(ip)
                .userAgent(userAgent != null
                        ? userAgent.substring(0, Math.min(userAgent.length(), 512))
                        : null)
                .lastUsedAt(LocalDateTime.now())
                .build();

        session = sessionRepository.save(session);

        // Generate access token with embedded sessionId for session validation
        String accessToken = jwtUtil.generateAccessToken(user, session.getId());

        String firstName = user.getFirstName() != null ? user.getFirstName().trim() : "";
        String lastName = user.getLastName() != null ? user.getLastName().trim() : "";
        String fullName = (firstName + " " + lastName).trim();

        return new AuthTokenResponse(
                accessToken,
                rawRefreshToken,
                fullName,
                "Bearer",
                jwtUtil.getAccessTokenExpiryMs(),
                jwtUtil.getRefreshTokenExpiryMs()
        );
    }

    private void checkAccountStatus(User user) {
        if (user.isDeleted()) {
            throw new AuthException("This account has been deleted.");
        }
        if (!user.isActive()) {
            throw new AuthException(
                    "Account is not yet activated. Please verify your email or phone.");
        }
        if (user.isLocked()) {
            throw new AccountLockedException(
                    "Account is temporarily locked. Please try again later.");
        }
    }

    private void assignDefaultRoles(User user) {
        Set<String> existingRoles = user.getUserRoles().stream()
                .map(ur -> ur.getRole().getName())
                .collect(Collectors.toSet());

        DEFAULT_SIGNUP_ROLES.stream()
                .filter(roleName -> !existingRoles.contains(roleName))
                .forEach(roleName ->
                        roleRepository.findByName(roleName).ifPresent(role -> {
                            UserRole userRole = UserRole.builder()
                                    .user(user)
                                    .role(role)
                                    .build();
                            user.getUserRoles().add(userRole);
                        })
                );
    }

    private PhoneUtil.ParsedPhone parsePhone(String dialCode, String phone, String isoCode) {
        PhoneUtil.ParsedPhone parsed = phoneUtil.parseAndValidate(phone, isoCode.toUpperCase());

        String expectedDialCode = dialCode.startsWith("+") ? dialCode : "+" + dialCode;
        if (!parsed.callingCode().equals(expectedDialCode)) {
            throw new IllegalArgumentException(
                    "Country code mismatch: dial code " + dialCode +
                            " does not match country " + isoCode.toUpperCase() + ".");
        }

        return parsed;
    }

    private static String getIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
