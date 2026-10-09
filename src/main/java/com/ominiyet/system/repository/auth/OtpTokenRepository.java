package com.ominiyet.system.repository.auth;

import com.ominiyet.system.entity.auth.OtpToken;
import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.enums.auth.TokenType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OtpTokenRepository extends JpaRepository<OtpToken, UUID> {

    Optional<OtpToken> findTopByUserAndTokenTypeAndIsInvalidatedFalseOrderByCreatedAtDesc(
            User user, TokenType tokenType);

    @Modifying
    @Query("UPDATE OtpToken o SET o.isInvalidated = true " +
           "WHERE o.user = :user AND o.tokenType = :tokenType AND o.isInvalidated = false")
    void invalidateAllByUserAndTokenType(
            @Param("user") User user,
            @Param("tokenType") TokenType tokenType);
}
