package com.ominiyet.system.util;

import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.repository.auth.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ExtractAuthHeader {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public UUID extractUserId(String authHeader) {
        String token = authHeader.startsWith("Bearer ")
                ? authHeader.substring(7)
                : authHeader;
        String subject = jwtUtil.extractAllClaims(token).getSubject();
        return UUID.fromString(subject);
    }

    public User findUserById(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + userId));
    }
}
