package com.ominiyet.system.config.db;

import com.ominiyet.system.entity.auth.Role;
import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.entity.auth.UserRole;
import com.ominiyet.system.enums.auth.AuthProvider;
import com.ominiyet.system.repository.auth.RoleRepository;
import com.ominiyet.system.repository.auth.UserRepository;
import com.ominiyet.system.util.PhoneUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PhoneUtil phoneUtil;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            RoleRepository roleRepository,
            UserRepository userRepository,
            PhoneUtil phoneUtil,
            PasswordEncoder passwordEncoder
    ) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.phoneUtil = phoneUtil;
        this.passwordEncoder = passwordEncoder;
    }

    private static final String HOST_PHONE = "714911257";
    private static final String HOST_COUNTRY_CODE = "+94";
    private static final String HOST_FIRST_NAME = "Hasika";
    private static final String HOST_LAST_NAME = "Sandaruwan";
    private static final String HOST_EMAIL = "hasikasandaruwan.info@gmail.com";
    private static final String HOST_PASSWORD = "Hasika@1234";

    private static final Map<String, String> SYSTEM_ROLES = Map.of(
            "HOST",    "Host Administrator",
            "ADMIN",   "Administrator",
            "USER",    "Registered User",
            "MANAGER", "Villa Manager"
    );

    @Override
    @Transactional
    public void run(String... args) {
        seedRoles();
        seedHostUser();
    }

    private void seedRoles() {
        SYSTEM_ROLES.forEach((name, displayName) -> {
            if (roleRepository.findByName(name).isEmpty()) {
                Role role = Role.builder()
                        .name(name)
                        .displayName(displayName)
                        .description("System role: " + displayName)
                        .isSystemRole(true)
                        .isActive(true)
                        .build();
                roleRepository.save(role);
                log.info("DataInitializer: created role '{}'", name);
            } else {
                log.debug("DataInitializer: role '{}' already exists — skipping.", name);
            }
        });
    }

    private void seedHostUser() {
        // Normalize host phone: support "+94 0714911257", "0714911257", "714911257", etc.
        String cleaned = HOST_PHONE.trim().replaceAll("[\\s\\-\\(\\)]", "");
        String rawPhone;
        if (cleaned.startsWith("+")) {
            if (cleaned.startsWith("+940")) {
                rawPhone = "+94" + cleaned.substring(4);
            } else {
                rawPhone = cleaned;
            }
        } else {
            String nationalWithoutZero = cleaned.replaceFirst("^0+", "");
            rawPhone = HOST_COUNTRY_CODE.trim() + nationalWithoutZero;
        }

        PhoneUtil.ParsedPhone parsed;
        try {
            parsed = phoneUtil.parseAndValidate(rawPhone);
        } catch (Exception e) {
            log.error("DataInitializer: invalid host phone '{}': {}", rawPhone, e.getMessage());
            return;
        }

        String localNumber = parsed.subscriberNumber();
        String callingCode = parsed.callingCode().replace("+", "");

        List<Role> allRoles = roleRepository.findAllByNameIn(
                List.of("HOST", "ADMIN", "USER", "MANAGER"));

        // Locate existing host: by email, by phone, or by existing HOST role
        User existingHost = userRepository.findByEmail(HOST_EMAIL)
                .or(() -> userRepository.findByContactNumberAndDialCode(localNumber, callingCode))
                .or(() -> userRepository.findAllByRoleName("HOST").stream().findFirst())
                .orElse(null);

        if (existingHost != null) {
            existingHost.setEmail(HOST_EMAIL);
            existingHost.setPasswordHash(passwordEncoder.encode(HOST_PASSWORD));
            existingHost.setFirstName(HOST_FIRST_NAME);
            existingHost.setLastName(HOST_LAST_NAME);
            existingHost.setContactNumber(localNumber);
            existingHost.setDialCode(callingCode);
            existingHost.setCountryCode(parsed.countryCode());
            existingHost.setActive(true);
            existingHost.setEmailVerified(true);
            existingHost.setContactVerified(true);
            existingHost.setDeleted(false);
            existingHost.setDeletedAt(null);
            existingHost.resetFailedAttempts();
            existingHost.setAuthProvider(AuthProvider.EMAIL_PASSWORD);

            for (Role role : allRoles) {
                boolean hasRole = existingHost.getUserRoles().stream()
                        .anyMatch(ur -> ur.getRole().getName().equals(role.getName()));
                if (!hasRole) {
                    existingHost.getUserRoles().add(UserRole.builder().user(existingHost).role(role).build());
                }
            }

            userRepository.save(existingHost);
            log.info("DataInitializer: verified, unlocked, and activated HOST account '{}' (+{}{}) with hardcoded credentials.",
                    HOST_EMAIL, callingCode, localNumber);
            return;
        }

        User host = User.builder()
                .firstName(HOST_FIRST_NAME)
                .lastName(HOST_LAST_NAME)
                .email(HOST_EMAIL)
                .passwordHash(passwordEncoder.encode(HOST_PASSWORD))
                .emailVerified(true)
                .contactNumber(localNumber)
                .dialCode(callingCode)
                .countryCode(parsed.countryCode())
                .authProvider(AuthProvider.EMAIL_PASSWORD)
                .contactVerified(true)
                .isActive(true)
                .isDeleted(false)
                .failedLoginAttempts(0)
                .build();

        for (Role role : allRoles) {
            UserRole userRole = UserRole.builder()
                    .user(host)
                    .role(role)
                    .build();
            host.getUserRoles().add(userRole);
        }

        userRepository.save(host);

        log.info("DataInitializer: HOST account created for {} {} ({}) with hardcoded credentials.",
                HOST_FIRST_NAME, HOST_LAST_NAME, parsed.e164());
    }
}
