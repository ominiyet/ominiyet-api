package com.ominiyet.system.repository.auth;

import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.entity.auth.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserSessionRepository extends JpaRepository<UserSession, UUID> {

    Optional<UserSession> findByRefreshTokenHash(String refreshTokenHash);

    @Modifying
    @Query("UPDATE UserSession s SET s.revokedAt = :now, s.revokeReason = 'ALL_SESSIONS_REVOKED' " +
           "WHERE s.user = :user AND s.revokedAt IS NULL")
    void revokeAllByUser(
            @Param("user") User user,
            @Param("now") LocalDateTime now);

    /**
     * Revoke all active sessions for a user with a specific reason.
     * Used for single-session enforcement (reason = "SESSION_REPLACED")
     * and for "sign out of all devices" (reason = "ALL_SESSIONS_REVOKED").
     */
    @Modifying
    @Query("UPDATE UserSession s SET s.revokedAt = :now, s.revokeReason = :reason " +
           "WHERE s.user = :user AND s.revokedAt IS NULL")
    void revokeAllByUserWithReason(
            @Param("user") User user,
            @Param("now") LocalDateTime now,
            @Param("reason") String reason);
}
