package com.ominiyet.system.util;

import com.ominiyet.system.entity.auth.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.*;
import java.util.stream.Collectors;

/**
 * JWT utility for generating and validating access tokens and refresh tokens.
 * Access tokens embed a sessionId claim for single-session enforcement.
 */
@Component
public class JwtUtil {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private final SecretKey key;
    private final long accessTokenExpiryMs;
    private final long refreshTokenExpiryMs;

    public JwtUtil(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.access-token-expiry-ms}") long accessTokenExpiryMs,
            @Value("${app.jwt.refresh-token-expiry-ms}") long refreshTokenExpiryMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenExpiryMs = accessTokenExpiryMs;
        this.refreshTokenExpiryMs = refreshTokenExpiryMs;
    }

    // ── Access Token ──────────────────────────────────────────────────────────

    public String generateAccessToken(User user, UUID sessionId) {
        Set<String> roles = user.getUserRoles().stream()
                .filter(userRole -> !userRole.isExpired())
                .map(userRole -> userRole.getRole().getName())
                .collect(Collectors.toSet());

        String firstName = user.getFirstName() != null ? user.getFirstName().trim() : "";
        String lastName = user.getLastName() != null ? user.getLastName().trim() : "";
        String fullName = (firstName + " " + lastName).trim();

        Map<String, Object> claims = new HashMap<>();
        claims.put("email",     emailOrEmpty(user));
        claims.put("phone",     phoneE164(user));
        claims.put("roles",     roles);
        claims.put("status",    status(user));
        claims.put("sessionId", sessionId.toString());
        claims.put("firstName", firstName);
        claims.put("lastName",  lastName);
        claims.put("fullName",  fullName);

        return Jwts.builder()
                .subject(user.getId().toString())
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + accessTokenExpiryMs))
                .signWith(key)
                .compact();
    }

    // ── Refresh Token ─────────────────────────────────────────────────────────

    public String generateRawRefreshToken() {
        byte[] bytes = new byte[32];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    public String hashRefreshToken(String rawToken) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(rawToken.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Failed to hash refresh token", e);
        }
    }

    public long getRefreshTokenExpiryMs() {
        return refreshTokenExpiryMs;
    }

    // ── Parse / Validate ──────────────────────────────────────────────────────

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractSubject(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean isValid(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public UUID extractUserId(String token) {
        String subject = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
        return UUID.fromString(subject);
    }

    public UUID extractSessionId(String token) {
        Claims claims = extractAllClaims(token);
        String sid = (String) claims.get("sessionId");
        return sid != null ? UUID.fromString(sid) : null;
    }

    public long getAccessTokenExpiryMs() {
        return accessTokenExpiryMs;
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private static String emailOrEmpty(User user) {
        return user.getEmail() == null ? "" : user.getEmail();
    }

    private static String phoneE164(User user) {
        if (user.getDialCode() == null || user.getContactNumber() == null) {
            return "";
        }
        return "+" + user.getDialCode() + user.getContactNumber();
    }

    private static String status(User user) {
        if (user.isDeleted()) return "DELETED";
        if (user.isLocked())  return "LOCKED";
        if (!user.isActive()) return "INACTIVE";
        return "ACTIVE";
    }
}
