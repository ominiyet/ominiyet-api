package com.ominiyet.system.service.auth;

import com.ominiyet.system.dto.request.*;
import com.ominiyet.system.dto.response.AuthTokenResponse;
import com.ominiyet.system.dto.response.OtpSentResponse;
import jakarta.servlet.http.HttpServletRequest;

import java.util.UUID;

public interface AuthService {

    OtpSentResponse emailSignup(EmailSignupRequest req, HttpServletRequest httpReq);

    OtpSentResponse phoneSignup(PhoneSignupRequest req, HttpServletRequest httpReq);

    AuthTokenResponse verifyPhoneSignupOtp(VerifyPhoneOtpRequest req, HttpServletRequest httpReq);

    AuthTokenResponse emailLogin(EmailLoginRequest req, HttpServletRequest httpReq);

    OtpSentResponse sendLoginOtp(PhoneLoginRequest req, HttpServletRequest httpReq);

    AuthTokenResponse verifyLoginOtp(VerifyPhoneOtpRequest req, HttpServletRequest httpReq);

    AuthTokenResponse verifyEmail(VerifyEmailRequest req, HttpServletRequest httpReq);

    OtpSentResponse resendEmailVerification(ResendOrRequestByEmailRequest req, HttpServletRequest httpReq);

    OtpSentResponse forgotPassword(ResendOrRequestByEmailRequest req, HttpServletRequest httpReq);

    OtpSentResponse resendForgotPassword(ResendOrRequestByEmailRequest req, HttpServletRequest httpReq);

    OtpSentResponse resendPhoneSignupOtp(PhoneLoginRequest req, HttpServletRequest httpReq);

    void resetPassword(ResetPasswordRequest req, HttpServletRequest httpReq);

    AuthTokenResponse refreshTokens(RefreshTokenRequest req, HttpServletRequest httpReq);

    void logout(RefreshTokenRequest req, HttpServletRequest httpReq);

    void logoutAll(UUID userId, HttpServletRequest httpReq);
}
