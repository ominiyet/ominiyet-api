package com.ominiyet.system.dto.response;

public record AuthTokenResponse(
        String accessToken,
        String refreshToken,
        String fullName,
        String tokenType,       // always "Bearer"
        long accessExpiresIn,   // milliseconds until access token expires
        long refreshExpiresIn   // milliseconds until refresh token expires
) {}
