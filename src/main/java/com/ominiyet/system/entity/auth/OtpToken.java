package com.ominiyet.system.entity.auth;

import com.ominiyet.system.enums.auth.TokenType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
    name = "otp_tokens",
    indexes = {
        @Index(name = "idx_otp_tokens_user_id",   columnList = "user_id"),
        @Index(name = "idx_otp_tokens_user_type",  columnList = "user_id, token_type"),
        @Index(name = "idx_otp_tokens_expires_at", columnList = "expires_at")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtpToken {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    // ── Relationships ─────────────────────────────────────────────────────────

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_otp_tokens_user"))
    private User user;

    // ── Token data ────────────────────────────────────────────────────────────

    @Enumerated(EnumType.STRING)
    @Column(name = "token_type", nullable = false, length = 40)
    private TokenType tokenType;

    @Column(name = "code_hash", nullable = false, length = 255)
    private String codeHash;

    @Column(name = "sent_to", nullable = false, length = 255)
    private String sentTo;

    // ── Lifecycle ─────────────────────────────────────────────────────────────

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "used_at")
    private LocalDateTime usedAt;

    @Column(name = "failed_attempts", nullable = false)
    @Builder.Default
    private int failedAttempts = 0;

    @Column(name = "is_invalidated", nullable = false)
    @Builder.Default
    private boolean isInvalidated = false;

    @Column(name = "requested_from_ip", length = 45)
    private String requestedFromIp;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // ── Helpers ───────────────────────────────────────────────────────────────

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }

    public boolean isUsed() {
        return usedAt != null;
    }

    public boolean isValid() {
        return !isExpired() && !isUsed() && !isInvalidated;
    }

    public void markUsed() {
        this.usedAt = LocalDateTime.now();
    }

    public void invalidate() {
        this.isInvalidated = true;
    }
}
