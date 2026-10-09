package com.ominiyet.system.service.auth;

import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.enums.auth.TokenType;

public interface OtpService {

    void issueEmailOtp(User user, TokenType tokenType, String ipAddress);

    String issuePhoneOtp(User user, TokenType tokenType, String ipAddress);

    void verifyOtp(User user, TokenType tokenType, String rawCode);

    static String maskEmail(String email) {
        if (email == null || !email.contains("@")) return "****";
        int atIdx = email.indexOf('@');
        String local = email.substring(0, atIdx);
        String domain = email.substring(atIdx);
        if (local.length() <= 1) return "*" + domain;
        return local.charAt(0) + "***" + domain;
    }
}
