package com.ominiyet.system.dto.response.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String contactNumber;
    private String dialCode;
    private String countryCode;
    private String authProvider;
    private boolean emailVerified;
    private boolean contactVerified;
    private boolean isActive;
    private boolean isDeleted;
    private boolean isLocked;
    private LocalDateTime lockedUntil;
    private String status; // "ACTIVE", "INACTIVE", "LOCKED", "DELETED"
    private List<String> roles;
    private String profilePictureUrl;
    private LocalDateTime lastLoginAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
