package com.ominiyet.system.entity.auth;

import com.ominiyet.system.enums.auth.AuthProvider;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Tracks active authenticated sessions for each user.
 *
 * Each successful login creates a new session row with a refresh token.
 * Access tokens (short-lived JWTs) are stateless and reference the session_id
 * in their claims — revoking the session immediately blocks token refresh.
 *
 * Supports "sign out of all devices" by bulk-revoking all sessions for a user.
 */
@Entity
@Table(
    name = "user_sessions",
    indexes = {
        @Index(name = "idx_sessions_user_id",       columnList = "user_id"),
        @Index(name = "idx_sessions_refresh_token",  columnList = "refresh_token_hash", unique = true),
        @Index(name = "idx_sessions_expires_at",     columnList = "expires_at")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserSession {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    // ── Relationships ─────────────────────────────────────────────────────────

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_sessions_user"))
    private User user;

    // ── Token data ────────────────────────────────────────────────────────────

    @Column(name = "refresh_token_hash", nullable = false, unique = true, length = 255)
    private String refreshTokenHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "auth_provider", nullable = false, length = 30)
    private AuthProvider authProvider;

    // ── Expiry & revocation ───────────────────────────────────────────────────

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "revoked_at")
    private LocalDateTime revokedAt;

    @Column(name = "revoke_reason", length = 100)
    private String revokeReason;   // e.g. "LOGOUT", "ALL_SESSIONS_REVOKED", "SESSION_REPLACED"

    // ── Device / client metadata ──────────────────────────────────────────────

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "user_agent", length = 512)
    private String userAgent;

    @Column(name = "device_name", length = 150)
    private String deviceName;

    @Column(name = "last_used_at")
    private LocalDateTime lastUsedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // ── Helpers ───────────────────────────────────────────────────────────────

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }

    public boolean isRevoked() {
        return revokedAt != null;
    }

    public boolean isActive() {
        return !isExpired() && !isRevoked();
    }

    public void revoke(String reason) {
        this.revokedAt = LocalDateTime.now();
        this.revokeReason = reason;
    }
}
