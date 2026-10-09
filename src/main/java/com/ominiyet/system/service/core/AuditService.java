package com.ominiyet.system.service.core;

import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.enums.core.AuditAction;
import jakarta.servlet.http.HttpServletRequest;

import java.util.UUID;

public interface AuditService {

    void log(User user, AuditAction action, String description, String metadata, HttpServletRequest request);

    void log(User user, AuditAction action, String description, HttpServletRequest request);

    void log(User user, AuditAction action, String description, UUID sessionId, HttpServletRequest request);
}
