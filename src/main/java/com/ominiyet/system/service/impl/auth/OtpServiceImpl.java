package com.ominiyet.system.service.impl.auth;

import com.ominiyet.system.entity.auth.OtpToken;
import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.enums.auth.TokenType;
import com.ominiyet.system.exceptions.AuthException;
import com.ominiyet.system.exceptions.OtpExpiredException;
import com.ominiyet.system.exceptions.TooManyRequestsException;
import com.ominiyet.system.repository.auth.OtpTokenRepository;
import com.ominiyet.system.service.auth.MailService;
import com.ominiyet.system.service.auth.NotifyService;
import com.ominiyet.system.service.auth.OtpService;
import com.ominiyet.system.util.OtpUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class OtpServiceImpl implements OtpService {

    private final OtpTokenRepository otpTokenRepository;
    private final MailService mailService;
    private final NotifyService notifyService;
    private final PasswordEncoder passwordEncoder;
    private final StringRedisTemplate redisTemplate;

    @Value("${app.otp.expiry-seconds:300}")
    private int otpExpirySeconds;

    @Value("${app.otp.reset-expiry-seconds:600}")
    private int resetOtpExpirySeconds;

    @Value("${app.otp.max-attempts:5}")
    private int maxOtpAttempts;

    @Value("${app.otp.cooldown-seconds:30}")
    private int cooldownSeconds;

    // ── Issue OTPs ────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public void issueEmailOtp(User user, TokenType tokenType, String ipAddress) {
        enforceResendCooldown(user.getId().toString(), tokenType);

        int expiry = (tokenType == TokenType.PASSWORD_RESET_OTP)
                ? resetOtpExpirySeconds : otpExpirySeconds;

        String rawCode = OtpUtil.generate();
        persistOtp(user, tokenType, rawCode, user.getEmail(), expiry, ipAddress);

        // Dispatch
        if (tokenType == TokenType.EMAIL_VERIFICATION_OTP) {
            mailService.sendEmailVerificationOtp(user.getEmail(), user.getFirstName(), rawCode);
        } else {
            mailService.sendPasswordResetOtp(user.getEmail(), user.getFirstName(), rawCode);
        }

        setResendCooldown(user.getId().toString(), tokenType);
    }

    @Override
    @Transactional
    public String issuePhoneOtp(User user, TokenType tokenType, String ipAddress) {
        enforceResendCooldown(user.getId().toString(), tokenType);

        String rawCode = OtpUtil.generate();
        String phoneE164 = "+" + user.getDialCode() + user.getContactNumber();
        persistOtp(user, tokenType, rawCode, phoneE164, otpExpirySeconds, ipAddress);

        notifyService.sendOtp(phoneE164, rawCode);

        setResendCooldown(user.getId().toString(), tokenType);
        return rawCode;
    }

    // ── Verify OTPs ───────────────────────────────────────────────────────────

    @Override
    @Transactional(noRollbackFor = {AuthException.class, OtpExpiredException.class})
    public void verifyOtp(User user, TokenType tokenType, String rawCode) {
        OtpToken token = otpTokenRepository
                .findTopByUserAndTokenTypeAndIsInvalidatedFalseOrderByCreatedAtDesc(user, tokenType)
                .orElseThrow(() -> new AuthException("No OTP found. Please request a new one."));

        if (token.isExpired()) {
            token.invalidate();
            otpTokenRepository.save(token);
            throw new OtpExpiredException("OTP has expired. Please request a new one.");
        }

        if (token.isUsed()) {
            throw new AuthException("OTP has already been used.");
        }

        if (token.getFailedAttempts() >= maxOtpAttempts) {
            token.invalidate();
            otpTokenRepository.save(token);
            throw new AuthException("Too many incorrect OTP attempts. Please request a new code.");
        }

        if (!passwordEncoder.matches(rawCode, token.getCodeHash())) {
            token.setFailedAttempts(token.getFailedAttempts() + 1);
            otpTokenRepository.save(token);
            int remaining = maxOtpAttempts - token.getFailedAttempts();
            throw new AuthException("Invalid OTP. " + remaining + " attempt(s) remaining.");
        }

        // Code matches — mark used and invalidate any siblings
        token.markUsed();
        otpTokenRepository.save(token);
        otpTokenRepository.invalidateAllByUserAndTokenType(user, tokenType);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private void persistOtp(User user, TokenType type, String rawCode,
                            String sentTo, int expirySeconds, String ipAddress) {
        // Invalidate all previous active tokens of this type first
        otpTokenRepository.invalidateAllByUserAndTokenType(user, type);

        OtpToken otp = OtpToken.builder()
                .user(user)
                .tokenType(type)
                .codeHash(passwordEncoder.encode(rawCode))
                .sentTo(sentTo)
                .expiresAt(LocalDateTime.now().plusSeconds(expirySeconds))
                .requestedFromIp(ipAddress)
                .build();

        otpTokenRepository.save(otp);
    }

    private String cooldownKey(String userId, TokenType tokenType) {
        return "otp:cooldown:" + userId + ":" + tokenType.name();
    }

    private void enforceResendCooldown(String userId, TokenType tokenType) {
        try {
            String key = cooldownKey(userId, tokenType);
            if (Boolean.TRUE.equals(redisTemplate.hasKey(key))) {
                Long ttl = redisTemplate.getExpire(key);
                long wait = (ttl != null && ttl > 0) ? ttl : cooldownSeconds;
                throw new TooManyRequestsException(
                        "Please wait " + wait + " second(s) before requesting another OTP.");
            }
        } catch (TooManyRequestsException e) {
            throw e;
        } catch (Exception e) {
            log.warn("Redis unavailable for cooldown check: {}", e.getMessage());
        }
    }

    private void setResendCooldown(String userId, TokenType tokenType) {
        try {
            redisTemplate.opsForValue().set(
                    cooldownKey(userId, tokenType),
                    "1",
                    Duration.ofSeconds(cooldownSeconds)
            );
        } catch (Exception e) {
            log.warn("Redis unavailable to set cooldown: {}", e.getMessage());
        }
    }
}
