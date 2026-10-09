package com.ominiyet.system.enums.core;

public enum AuditAction {
    // ── Authentication ────────────────────────────────────────────────────────
    LOGIN_SUCCESS,
    LOGIN_FAILED,
    LOGIN_LOCKED,               // account locked after too many failed attempts
    LOGOUT,

    // ── OTP ───────────────────────────────────────────────────────────────────
    OTP_REQUESTED,
    OTP_VERIFIED,
    OTP_FAILED,                 // wrong code entered
    OTP_EXPIRED,
    OTP_RESENT,

    // ── Password ──────────────────────────────────────────────────────────────
    PASSWORD_RESET_REQUESTED,
    PASSWORD_RESET_COMPLETED,
    PASSWORD_CHANGED,           // in-session password change (not via reset)

    // ── Account lifecycle ─────────────────────────────────────────────────────
    ACCOUNT_CREATED,
    ACCOUNT_UPDATED,
    ACCOUNT_DEACTIVATED,
    ACCOUNT_REACTIVATED,
    ACCOUNT_DELETED,
    EMAIL_VERIFIED,

    // ── Role management ───────────────────────────────────────────────────────
    ROLE_ASSIGNED,
    ROLE_REVOKED,

    // ── Session management ────────────────────────────────────────────────────
    SESSION_CREATED,
    SESSION_REVOKED,
    ALL_SESSIONS_REVOKED        // e.g. "sign out of all devices"
}
