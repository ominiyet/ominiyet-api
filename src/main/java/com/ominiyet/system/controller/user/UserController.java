package com.ominiyet.system.controller.user;

import com.ominiyet.system.dto.request.user.PhoneInviteRequest;
import com.ominiyet.system.dto.request.user.PhoneInviteVerifyRequest;
import com.ominiyet.system.dto.request.user.UserCreateRequest;
import com.ominiyet.system.dto.request.user.UserPasswordResetRequest;
import com.ominiyet.system.dto.request.user.UserRoleUpdateRequest;
import com.ominiyet.system.dto.request.user.UserStatusUpdateRequest;
import com.ominiyet.system.dto.request.user.UserUpdateRequest;
import com.ominiyet.system.dto.response.OtpSentResponse;
import com.ominiyet.system.dto.response.user.UserResponse;
import com.ominiyet.system.service.user.UserService;
import com.ominiyet.system.util.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping({"/api/v1/users", "/api/v1/user"})
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    /**
     * Get all users with optional filtering (Host/Admin role required)
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String role) {

        log.info("Admin requested user list with search='{}', status='{}', role='{}'", search, status, role);
        List<UserResponse> users = userService.getAllUsers(search, status, role);
        return ResponseEntity.ok(ApiResponse.ok("Users retrieved successfully.", users));
    }

    /**
     * Get current authenticated user details
     */
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.fail("Authentication required"));
        }
        try {
            UUID userId = UUID.fromString(authentication.getName());
            UserResponse user = userService.getUserById(userId);
            return ResponseEntity.ok(ApiResponse.ok("User profile retrieved successfully.", user));
        } catch (Exception e) {
            log.error("Failed to fetch user profile for {}: {}", authentication.getName(), e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.fail("Unable to fetch user profile: " + e.getMessage()));
        }
    }

    /**
     * Get user by ID (Host/Admin role required)
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable UUID id) {
        log.info("Admin requested user details for ID: {}", id);
        UserResponse user = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponse.ok("User retrieved successfully.", user));
    }

    /**
     * Create a new user (Host/Admin role required)
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> createUser(
            @Valid @RequestBody UserCreateRequest request) {

        log.info("Admin requested creation of user: {} {}", request.getFirstName(), request.getLastName());
        UserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("User created successfully.", response));
    }

    /**
     * Initiate user invitation by sending a verification OTP to phone (Host/Admin role required)
     */
    @PostMapping("/phone-invite/initiate")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<OtpSentResponse>> initiatePhoneInvite(
            @Valid @RequestBody PhoneInviteRequest request,
            HttpServletRequest httpReq) {

        log.info("Admin initiated phone invite for {} {} ({})", request.getFirstName(), request.getLastName(), request.getPhone());
        OtpSentResponse response = userService.initiatePhoneInvite(request, getIp(httpReq));
        return ResponseEntity.ok(ApiResponse.ok("Verification code sent to user phone.", response));
    }

    /**
     * Complete user creation by verifying phone OTP (Host/Admin role required)
     */
    @PostMapping("/phone-invite/verify")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> verifyPhoneInvite(
            @Valid @RequestBody PhoneInviteVerifyRequest request) {

        log.info("Admin verifying phone invite for phone {}", request.getPhone());
        UserResponse response = userService.verifyPhoneInvite(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("User successfully verified and created via Phone OTP.", response));
    }

    private String getIp(HttpServletRequest request) {
        if (request == null) return "127.0.0.1";
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isBlank() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip != null && ip.contains(",") ? ip.split(",")[0].trim() : ip;
    }

    /**
     * Update an existing user (Host/Admin role required)
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable UUID id,
            @Valid @RequestBody UserUpdateRequest request) {

        log.info("Admin requested update for user ID: {}", id);
        UserResponse response = userService.updateUser(id, request);
        return ResponseEntity.ok(ApiResponse.ok("User updated successfully.", response));
    }

    /**
     * Update user roles (Host/Admin role required)
     */
    @PutMapping("/{id}/roles")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUserRoles(
            @PathVariable UUID id,
            @Valid @RequestBody UserRoleUpdateRequest request) {

        log.info("Admin requested role update for user ID: {} to {}", id, request.getRoles());
        UserResponse response = userService.updateUserRoles(id, request);
        return ResponseEntity.ok(ApiResponse.ok("User roles updated successfully.", response));
    }

    /**
     * Reset user password (Host/Admin role required)
     */
    @PatchMapping("/{id}/password")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUserPassword(
            @PathVariable UUID id,
            @Valid @RequestBody UserPasswordResetRequest request) {

        log.info("Admin requested password reset for user ID: {}", id);
        UserResponse response = userService.updateUserPassword(id, request);
        return ResponseEntity.ok(ApiResponse.ok("User password updated successfully.", response));
    }

    /**
     * Update user status (Active, Inactive, Lock, Unlock) (Host/Admin role required)
     */
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUserStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UserStatusUpdateRequest request) {

        log.info("Admin requested status update for user ID: {} to {}", id, request.getStatus());
        UserResponse response = userService.updateUserStatus(id, request);
        return ResponseEntity.ok(ApiResponse.ok("User status updated successfully.", response));
    }

    /**
     * Delete user (Host/Admin role required)
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable UUID id) {
        log.info("Admin requested deletion of user ID: {}", id);
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.ok("User deleted successfully.", null));
    }
}
