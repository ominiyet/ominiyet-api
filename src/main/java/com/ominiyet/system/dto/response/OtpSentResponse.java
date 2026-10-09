package com.ominiyet.system.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record OtpSentResponse(
        String message,
        String maskedTarget,    // e.g. "••••@gmail.com" or "+94****57"
        int expiresInSeconds,
        String devOtp
) {
    public OtpSentResponse(String message, String maskedTarget, int expiresInSeconds) {
        this(message, maskedTarget, expiresInSeconds, null);
    }
}
