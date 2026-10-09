package com.ominiyet.system.service.auth;

public interface MailService {

    void sendEmailVerificationOtp(String toEmail, String firstName, String otp);

    void sendPasswordResetOtp(String toEmail, String firstName, String otp);

    void sendNotification(String toEmail, String subject, String body);
}
