package com.ominiyet.system.service.impl.core;

import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.entity.core.AuditLog;
import com.ominiyet.system.enums.core.AuditAction;
import com.ominiyet.system.repository.core.AuditLogRepository;
import com.ominiyet.system.service.core.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository auditLogRepository;

    @Override
    @Async
    public void log(User user, AuditAction action, String description,
                    String metadata, HttpServletRequest request) {
        persist(user, action, description, metadata, null, request);
    }

    @Override
    @Async
    public void log(User user, AuditAction action, String description, HttpServletRequest request) {
        persist(user, action, description, null, null, request);
    }

    @Override
    @Async
    public void log(User user, AuditAction action, String description,
                    UUID sessionId, HttpServletRequest request) {
        persist(user, action, description, null, sessionId, request);
    }

    private void persist(User user, AuditAction action, String description,
                         String metadata, UUID sessionId, HttpServletRequest request) {
        try {
            AuditLog entry = AuditLog.builder()
                    .user(user)
                    .userIdSnapshot(user != null ? user.getId() : null)
                    .action(action)
                    .description(description)
                    .metadata(metadata)
                    .sessionId(sessionId)
                    .ipAddress(extractIp(request))
                    .userAgent(request != null ? truncate(request.getHeader("User-Agent"), 512) : null)
                    .build();
            auditLogRepository.save(entry);
        } catch (Exception e) {
            log.error("Failed to write audit log: action={}, user={}, error={}",
                    action, user != null ? user.getId() : "null", e.getMessage());
        }
    }

    private String extractIp(HttpServletRequest request) {
        if (request == null) return null;
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return null;
        return value.length() > maxLen ? value.substring(0, maxLen) : value;
    }
}
