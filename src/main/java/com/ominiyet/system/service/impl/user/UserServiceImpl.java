package com.ominiyet.system.service.impl.user;

import com.ominiyet.system.dto.request.user.PhoneInviteRequest;
import com.ominiyet.system.dto.request.user.PhoneInviteVerifyRequest;
import com.ominiyet.system.dto.request.user.UserCreateRequest;
import com.ominiyet.system.dto.request.user.UserPasswordResetRequest;
import com.ominiyet.system.dto.request.user.UserRoleUpdateRequest;
import com.ominiyet.system.dto.request.user.UserStatusUpdateRequest;
import com.ominiyet.system.dto.request.user.UserUpdateRequest;
import com.ominiyet.system.dto.response.OtpSentResponse;
import com.ominiyet.system.dto.response.user.UserResponse;
import com.ominiyet.system.entity.auth.Role;
import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.entity.auth.UserRole;
import com.ominiyet.system.enums.auth.AuthProvider;
import com.ominiyet.system.enums.auth.TokenType;
import com.ominiyet.system.exceptions.ConflictException;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.auth.RoleRepository;
import com.ominiyet.system.repository.auth.UserRepository;
import com.ominiyet.system.service.auth.OtpService;
import com.ominiyet.system.service.user.UserService;
import com.ominiyet.system.util.PhoneUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final PhoneUtil phoneUtil;
    private final OtpService otpService;

    @Value("${app.notify.enabled:false}")
    private boolean notifyEnabled;

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers(String search, String status, String role) {
        log.info("Fetching all users with search='{}', status='{}', role='{}'", search, status, role);

        List<User> users = userRepository.findAll();

        return users.stream()
                // Search filter (name, email, contact number)
                .filter(u -> {
                    if (search == null || search.trim().isEmpty()) return true;
                    String q = search.trim().toLowerCase();
                    String fullName = ((u.getFirstName() != null ? u.getFirstName() : "") + " "
                            + (u.getLastName() != null ? u.getLastName() : "")).toLowerCase();
                    boolean matchName = fullName.contains(q);
                    boolean matchEmail = u.getEmail() != null && u.getEmail().toLowerCase().contains(q);
                    boolean matchContact = u.getContactNumber() != null && u.getContactNumber().contains(q);
                    return matchName || matchEmail || matchContact;
                })
                // Status filter
                .filter(u -> {
                    if (status == null || status.trim().isEmpty() || "ALL".equalsIgnoreCase(status.trim())) return true;
                    String s = status.trim().toUpperCase();
                    String userStatus = calculateStatus(u);
                    return userStatus.equalsIgnoreCase(s);
                })
                // Role filter
                .filter(u -> {
                    if (role == null || role.trim().isEmpty() || "ALL".equalsIgnoreCase(role.trim())) return true;
                    String targetRole = role.trim().toUpperCase();
                    return u.getUserRoles().stream()
                            .anyMatch(ur -> ur.getRole() != null && ur.getRole().getName().equalsIgnoreCase(targetRole));
                })
                // Sort by creation date descending
                .sorted((a, b) -> {
                    if (a.getCreatedAt() == null || b.getCreatedAt() == null) return 0;
                    return b.getCreatedAt().compareTo(a.getCreatedAt());
                })
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + id));
        return mapToResponse(user);
    }

    @Override
    @Transactional
    public UserResponse createUser(UserCreateRequest request) {
        log.info("Creating user: {} {}", request.getFirstName(), request.getLastName());

        // Validate unique email
        if (request.getEmail() != null && !request.getEmail().trim().isEmpty()) {
            if (userRepository.existsByEmail(request.getEmail().trim())) {
                throw new ConflictException("User with email '" + request.getEmail() + "' already exists.");
            }
        }

        // Validate unique phone
        if (request.getContactNumber() != null && request.getDialCode() != null) {
            if (userRepository.existsByContactNumberAndDialCode(request.getContactNumber().trim(), request.getDialCode().trim())) {
                throw new ConflictException("User with this contact number already exists.");
            }
        }

        String passwordHash = null;
        if (request.getPassword() != null && !request.getPassword().trim().isEmpty()) {
            passwordHash = passwordEncoder.encode(request.getPassword().trim());
        }

        AuthProvider provider = AuthProvider.EMAIL_PASSWORD;
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            provider = AuthProvider.CONTACT_OTP;
        }

        User user = User.builder()
                .firstName(request.getFirstName().trim())
                .lastName(request.getLastName().trim())
                .email(request.getEmail() != null ? request.getEmail().trim().toLowerCase() : null)
                .passwordHash(passwordHash)
                .contactNumber(request.getContactNumber() != null ? request.getContactNumber().trim() : null)
                .dialCode(request.getDialCode() != null ? request.getDialCode().trim() : null)
                .countryCode(request.getCountryCode() != null ? request.getCountryCode().trim().toUpperCase() : null)
                .authProvider(provider)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .emailVerified(true)
                .contactVerified(true)
                .isDeleted(false)
                .userRoles(new HashSet<>())
                .build();

        // Assign roles
        Set<String> roleNames = request.getRoles();
        if (roleNames == null || roleNames.isEmpty()) {
            roleNames = Set.of("USER");
        }

        for (String roleName : roleNames) {
            Role role = roleRepository.findByName(roleName.toUpperCase())
                    .orElseThrow(() -> new NotFoundException("Role not found: " + roleName));
            UserRole userRole = UserRole.builder()
                    .user(user)
                    .role(role)
                    .build();
            user.getUserRoles().add(userRole);
        }

        User saved = userRepository.save(user);
        log.info("User created successfully with ID: {}", saved.getId());
        return mapToResponse(saved);
    }

    @Override
    @Transactional
    public OtpSentResponse initiatePhoneInvite(PhoneInviteRequest request, String ipAddress) {
        log.info("Admin initiated phone invite for {} {} ({})", request.getFirstName(), request.getLastName(), request.getPhone());

        String defaultDial = request.getDialCode() != null ? request.getDialCode().replace("+", "").trim() : "94";
        String cleanPhone = request.getPhone().replaceFirst("^0+", "").trim();
        String raw = "+" + defaultDial + cleanPhone;
        PhoneUtil.ParsedPhone parsed = phoneUtil.parseAndValidate(raw);
        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        Optional<User> existingOpt = userRepository.findByContactNumberAndDialCode(localNumber, callingCode);
        User user;
        if (existingOpt.isPresent()) {
            user = existingOpt.get();
            if (user.isActive() && user.isContactVerified()) {
                throw new ConflictException("An active user with phone " + parsed.e164() + " already exists.");
            }
            user.setFirstName(request.getFirstName().trim());
            user.setLastName(request.getLastName().trim());
            if (request.getEmail() != null && !request.getEmail().isBlank()) {
                user.setEmail(request.getEmail().trim().toLowerCase());
            }
            user.setCountryCode(parsed.countryCode());
            user.setAuthProvider(AuthProvider.CONTACT_OTP);
            user = userRepository.save(user);
        } else {
            user = User.builder()
                    .firstName(request.getFirstName().trim())
                    .lastName(request.getLastName().trim())
                    .email(request.getEmail() != null && !request.getEmail().isBlank() ? request.getEmail().trim().toLowerCase() : null)
                    .contactNumber(localNumber)
                    .dialCode(callingCode)
                    .countryCode(parsed.countryCode())
                    .authProvider(AuthProvider.CONTACT_OTP)
                    .contactVerified(false)
                    .isActive(false)
                    .userRoles(new HashSet<>())
                    .build();
            user = userRepository.save(user);
        }

        String rawCode = otpService.issuePhoneOtp(user, TokenType.PHONE_SIGNUP_OTP, ipAddress);

        return new OtpSentResponse(
                "A 6-digit verification code has been sent to " + PhoneUtil.mask(parsed.e164()),
                PhoneUtil.mask(parsed.e164()),
                300,
                notifyEnabled ? null : rawCode
        );
    }

    @Override
    @Transactional(noRollbackFor = {com.ominiyet.system.exceptions.AuthException.class, com.ominiyet.system.exceptions.OtpExpiredException.class})
    public UserResponse verifyPhoneInvite(PhoneInviteVerifyRequest request) {
        log.info("Admin verifying phone invite OTP for phone {}", request.getPhone());

        String defaultDial = request.getDialCode() != null ? request.getDialCode().replace("+", "").trim() : "94";
        String cleanPhone = request.getPhone().replaceFirst("^0+", "").trim();
        String raw = "+" + defaultDial + cleanPhone;
        PhoneUtil.ParsedPhone parsed = phoneUtil.parseAndValidate(raw);
        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        User user = userRepository.findByContactNumberAndDialCode(localNumber, callingCode)
                .orElseThrow(() -> new NotFoundException("No pending invitation found for phone: " + parsed.e164()));

        otpService.verifyOtp(user, TokenType.PHONE_SIGNUP_OTP, request.getOtp().trim());

        user.setContactVerified(true);
        user.setActive(true);

        String targetRole = (request.getRole() != null && request.getRole().equalsIgnoreCase("ADMIN")) ? "ADMIN" : "USER";
        Role role = roleRepository.findByName(targetRole)
                .orElseThrow(() -> new NotFoundException("Role not found: " + targetRole));

        user.getUserRoles().clear();
        user.getUserRoles().add(UserRole.builder().user(user).role(role).build());
        if ("ADMIN".equals(targetRole)) {
            roleRepository.findByName("USER").ifPresent(r -> user.getUserRoles().add(UserRole.builder().user(user).role(r).build()));
        }

        User saved = userRepository.save(user);
        log.info("Phone invite verified and user activated: {} (Role: {})", saved.getId(), targetRole);
        return mapToResponse(saved);
    }

    @Override
    @Transactional
    public UserResponse updateUser(UUID id, UserUpdateRequest request) {
        log.info("Updating user ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + id));

        // Check email change conflict
        if (request.getEmail() != null && !request.getEmail().trim().isEmpty()) {
            String newEmail = request.getEmail().trim().toLowerCase();
            if (!newEmail.equalsIgnoreCase(user.getEmail()) && userRepository.existsByEmail(newEmail)) {
                throw new ConflictException("User with email '" + newEmail + "' already exists.");
            }
            user.setEmail(newEmail);
        }

        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());

        if (request.getContactNumber() != null && request.getDialCode() != null) {
            String newContact = request.getContactNumber().trim();
            String newDial = request.getDialCode().trim();
            boolean changed = !newContact.equals(user.getContactNumber()) || !newDial.equals(user.getDialCode());
            if (changed) {
                userRepository.findByContactNumberAndDialCode(newContact, newDial)
                        .filter(other -> !other.getId().equals(user.getId()))
                        .ifPresent(other -> {
                            throw new ConflictException("User with contact number '" + newDial + " " + newContact + "' already exists.");
                        });
            }
            user.setContactNumber(newContact);
            user.setDialCode(newDial);
        } else if (request.getContactNumber() != null) {
            user.setContactNumber(request.getContactNumber().trim());
        } else if (request.getDialCode() != null) {
            user.setDialCode(request.getDialCode().trim());
        }
        if (request.getCountryCode() != null) {
            user.setCountryCode(request.getCountryCode().trim().toUpperCase());
        }
        if (request.getIsActive() != null) {
            user.setActive(request.getIsActive());
        }

        if (request.getPassword() != null && !request.getPassword().trim().isEmpty()) {
            user.setPasswordHash(passwordEncoder.encode(request.getPassword().trim()));
        }

        // Update roles if provided
        if (request.getRoles() != null) {
            syncUserRoles(user, request.getRoles());
        }

        User updated = userRepository.save(user);
        log.info("User updated successfully with ID: {}", updated.getId());
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public UserResponse updateUserRoles(UUID id, UserRoleUpdateRequest request) {
        log.info("Updating roles for user ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + id));

        syncUserRoles(user, request.getRoles());

        User updated = userRepository.save(user);
        log.info("Roles updated successfully for user ID: {}", updated.getId());
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public UserResponse updateUserPassword(UUID id, UserPasswordResetRequest request) {
        log.info("Resetting password for user ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + id));

        user.setPasswordHash(passwordEncoder.encode(request.getPassword().trim()));
        user.resetFailedAttempts();

        User updated = userRepository.save(user);
        log.info("Password reset successfully for user ID: {}", updated.getId());
        return mapToResponse(updated);
    }

    private void syncUserRoles(User user, Set<String> roles) {
        if (roles == null || roles.isEmpty()) {
            return;
        }

        Set<String> targetRoles = roles.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toSet());

        // Remove roles no longer present
        user.getUserRoles().removeIf(ur -> ur.getRole() == null || !targetRoles.contains(ur.getRole().getName().toUpperCase()));

        // Currently assigned role names
        Set<String> currentRoleNames = user.getUserRoles().stream()
                .map(ur -> ur.getRole() != null ? ur.getRole().getName().toUpperCase() : null)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        // Add only new roles
        for (String roleName : targetRoles) {
            if (!currentRoleNames.contains(roleName)) {
                Role role = roleRepository.findByName(roleName)
                        .orElseThrow(() -> new NotFoundException("Role not found: " + roleName));
                UserRole userRole = UserRole.builder()
                        .user(user)
                        .role(role)
                        .build();
                user.getUserRoles().add(userRole);
            }
        }
    }

    @Override
    @Transactional
    public UserResponse updateUserStatus(UUID id, UserStatusUpdateRequest request) {
        log.info("Updating user status for ID: {} to {}", id, request.getStatus());
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + id));

        String action = request.getStatus().trim().toUpperCase();
        switch (action) {
            case "ACTIVE":
                user.setActive(true);
                user.setDeleted(false);
                user.resetFailedAttempts();
                break;
            case "INACTIVE":
                user.setActive(false);
                break;
            case "LOCKED":
                int duration = request.getLockDurationMinutes() != null ? request.getLockDurationMinutes() : 60;
                user.setLockedUntil(LocalDateTime.now().plusMinutes(duration));
                break;
            case "UNLOCKED":
                user.resetFailedAttempts();
                break;
            case "DELETED":
                user.setDeleted(true);
                user.setDeletedAt(LocalDateTime.now());
                user.setActive(false);
                break;
            default:
                throw new IllegalArgumentException("Unsupported status action: " + action);
        }

        User updated = userRepository.save(user);
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public void deleteUser(UUID id) {
        log.info("Deleting user with ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + id));

        user.setDeleted(true);
        user.setDeletedAt(LocalDateTime.now());
        user.setActive(false);
        userRepository.save(user);
        log.info("User soft-deleted with ID: {}", id);
    }

    private String calculateStatus(User user) {
        if (user.isDeleted()) return "DELETED";
        if (user.isLocked()) return "LOCKED";
        if (user.isActive()) return "ACTIVE";
        return "INACTIVE";
    }

    private UserResponse mapToResponse(User user) {
        List<String> roles = user.getUserRoles().stream()
                .map(ur -> ur.getRole() != null ? ur.getRole().getName() : null)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .contactNumber(user.getContactNumber())
                .dialCode(user.getDialCode())
                .countryCode(user.getCountryCode())
                .authProvider(user.getAuthProvider() != null ? user.getAuthProvider().name() : null)
                .emailVerified(user.isEmailVerified())
                .contactVerified(user.isContactVerified())
                .isActive(user.isActive())
                .isDeleted(user.isDeleted())
                .isLocked(user.isLocked())
                .lockedUntil(user.getLockedUntil())
                .status(calculateStatus(user))
                .roles(roles)
                .profilePictureUrl(user.getProfilePictureUrl())
                .lastLoginAt(user.getLastLoginAt())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}
