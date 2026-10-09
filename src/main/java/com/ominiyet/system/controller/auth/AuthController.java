package com.ominiyet.system.controller.auth;

import com.ominiyet.system.dto.request.*;
import com.ominiyet.system.dto.response.AuthTokenResponse;
import com.ominiyet.system.dto.response.OtpSentResponse;
import com.ominiyet.system.service.auth.AuthService;
import com.ominiyet.system.util.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // ── Email Signup ──────────────────────────────────────────────────────────

    @PostMapping("/signup/email")
    public ResponseEntity<ApiResponse<OtpSentResponse>> emailSignup(
            @Valid @RequestBody EmailSignupRequest request,
            HttpServletRequest httpRequest) {

        OtpSentResponse result = authService.emailSignup(request, httpRequest);
        return ResponseEntity.ok(
                ApiResponse.ok("Registration started. Please verify your email.", result));
    }

    // ── Phone Signup ──────────────────────────────────────────────────────────

    @PostMapping("/signup/phone")
    public ResponseEntity<ApiResponse<OtpSentResponse>> phoneSignup(
            @Valid @RequestBody PhoneSignupRequest request,
            HttpServletRequest httpRequest) {

        OtpSentResponse result = authService.phoneSignup(request, httpRequest);
        return ResponseEntity.ok(
                ApiResponse.ok("OTP sent. Please verify your phone number.", result));
    }

    @PostMapping("/signup/verify-otp")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> verifyPhoneSignupOtp(
            @Valid @RequestBody VerifyPhoneOtpRequest request,
            HttpServletRequest httpRequest) {

        AuthTokenResponse token = authService.verifyPhoneSignupOtp(request, httpRequest);
        return ResponseEntity.ok(
                ApiResponse.ok("Phone verified. Welcome to Ominiyet Villa!", token));
    }

    @PostMapping("/signup/phone/resend")
    public ResponseEntity<ApiResponse<OtpSentResponse>> resendPhoneSignupOtp(
            @Valid @RequestBody PhoneLoginRequest request,
            HttpServletRequest httpRequest) {

        OtpSentResponse result = authService.resendPhoneSignupOtp(request, httpRequest);
        return ResponseEntity.ok(
                ApiResponse.ok("A new code has been sent to your phone.", result));
    }

    // ── Email Login ───────────────────────────────────────────────────────────

    @PostMapping("/login/email")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> emailLogin(
            @Valid @RequestBody EmailLoginRequest request,
            HttpServletRequest httpRequest) {

        AuthTokenResponse token = authService.emailLogin(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Login successful.", token));
    }

    // ── Phone Login ───────────────────────────────────────────────────────────

    @PostMapping("/login/phone")
    public ResponseEntity<ApiResponse<OtpSentResponse>> sendLoginOtp(
            @Valid @RequestBody PhoneLoginRequest request,
            HttpServletRequest httpRequest) {

        OtpSentResponse result = authService.sendLoginOtp(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("OTP sent to your phone.", result));
    }

    @PostMapping("/login/verify-otp")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> verifyLoginOtp(
            @Valid @RequestBody VerifyPhoneOtpRequest request,
            HttpServletRequest httpRequest) {

        AuthTokenResponse token = authService.verifyLoginOtp(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Login successful.", token));
    }

    @PostMapping("/login/phone/resend")
    public ResponseEntity<ApiResponse<OtpSentResponse>> resendLoginOtp(
            @Valid @RequestBody PhoneLoginRequest request,
            HttpServletRequest httpRequest) {

        OtpSentResponse result = authService.sendLoginOtp(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("A new OTP has been sent to your phone.", result));
    }

    // ── Email Verification ────────────────────────────────────────────────────

    @PostMapping("/verify-email")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> verifyEmail(
            @Valid @RequestBody VerifyEmailRequest request,
            HttpServletRequest httpRequest) {

        AuthTokenResponse token = authService.verifyEmail(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Email verified successfully.", token));
    }

    @PostMapping("/verify-email/resend")
    public ResponseEntity<ApiResponse<OtpSentResponse>> resendEmailVerification(
            @Valid @RequestBody ResendOrRequestByEmailRequest request,
            HttpServletRequest httpRequest) {

        OtpSentResponse result = authService.resendEmailVerification(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Verification code resent.", result));
    }

    // ── Forgot / Reset Password ───────────────────────────────────────────────

    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse<OtpSentResponse>> forgotPassword(
            @Valid @RequestBody ResendOrRequestByEmailRequest request,
            HttpServletRequest httpRequest) {

        OtpSentResponse result = authService.forgotPassword(request, httpRequest);
        return ResponseEntity.ok(
                ApiResponse.ok("Password reset code sent to your email.", result));
    }

    @PostMapping("/forgot-password/resend")
    public ResponseEntity<ApiResponse<OtpSentResponse>> resendForgotPassword(
            @Valid @RequestBody ResendOrRequestByEmailRequest request,
            HttpServletRequest httpRequest) {

        OtpSentResponse result = authService.resendForgotPassword(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Password reset code resent.", result));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<Void>> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request,
            HttpServletRequest httpRequest) {

        authService.resetPassword(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Password updated successfully."));
    }

    // ── Token Refresh ─────────────────────────────────────────────────────────

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> refreshTokens(
            @Valid @RequestBody RefreshTokenRequest request,
            HttpServletRequest httpRequest) {

        AuthTokenResponse tokens = authService.refreshTokens(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Tokens refreshed.", tokens));
    }

    // ── Logout ────────────────────────────────────────────────────────────────

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(
            @Valid @RequestBody RefreshTokenRequest request,
            HttpServletRequest httpRequest) {

        authService.logout(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Logged out successfully."));
    }

    @PostMapping("/logout/all")
    public ResponseEntity<ApiResponse<Void>> logoutAll(Authentication authentication,
                                                       HttpServletRequest httpRequest) {
        UUID userId = UUID.fromString(authentication.getName());
        authService.logoutAll(userId, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Logged out from all devices."));
    }

    // ── Verify Host / Admin ───────────────────────────────────────────────────

    @GetMapping("/verify-host")
    public ResponseEntity<ApiResponse<Boolean>> verifyHost(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.fail("User is not authenticated."));
        }
        boolean isHost = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equalsIgnoreCase("ROLE_HOST") ||
                               a.getAuthority().equalsIgnoreCase("HOST") ||
                               a.getAuthority().equalsIgnoreCase("ROLE_ADMIN") ||
                               a.getAuthority().equalsIgnoreCase("ADMIN"));

        if (isHost) {
            return ResponseEntity.ok(ApiResponse.ok("User is a host/admin.", true));
        } else {
            return ResponseEntity.ok(ApiResponse.ok("User is not a host/admin.", false));
        }
    }
}
