package com.ominiyet.system.config.db;

import com.ominiyet.system.entity.auth.Role;
import com.ominiyet.system.entity.auth.User;
import com.ominiyet.system.entity.auth.UserRole;
import com.ominiyet.system.enums.auth.AuthProvider;
import com.ominiyet.system.repository.auth.RoleRepository;
import com.ominiyet.system.repository.auth.UserRepository;
import com.ominiyet.system.util.PhoneUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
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

    @Value("${app.init.host.phone:714911257}")
    private String hostPhone;

    @Value("${app.init.host.country-code:+94}")
    private String hostCountryCode;

    @Value("${app.init.host.first-name:Hasika}")
    private String hostFirstName;

    @Value("${app.init.host.last-name:Sandaruwan}")
    private String hostLastName;

    @Value("${app.init.host.email:hasikasandaruwan.info@gmail.com}")
    private String hostEmail;

    @Value("${app.init.host.password:Hasika@1234}")
    private String hostPassword;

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
        String cleaned = hostPhone.trim().replaceAll("[\\s\\-\\(\\)]", "");
        String rawPhone;
        if (cleaned.startsWith("+")) {
            if (cleaned.startsWith("+940")) {
                rawPhone = "+94" + cleaned.substring(4);
            } else {
                rawPhone = cleaned;
            }
        } else {
            String nationalWithoutZero = cleaned.replaceFirst("^0+", "");
            rawPhone = hostCountryCode.trim() + nationalWithoutZero;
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

        User existingHost = userRepository.findByEmail(hostEmail)
                .or(() -> userRepository.findByContactNumberAndDialCode(localNumber, callingCode))
                .orElse(null);

        if (existingHost != null) {
            boolean updated = false;
            if (!hostEmail.equalsIgnoreCase(existingHost.getEmail())) {
                existingHost.setEmail(hostEmail);
                updated = true;
            }
            if (!existingHost.isEmailVerified()) {
                existingHost.setEmailVerified(true);
                updated = true;
            }
            if (existingHost.getPasswordHash() == null || !passwordEncoder.matches(hostPassword, existingHost.getPasswordHash())) {
                existingHost.setPasswordHash(passwordEncoder.encode(hostPassword));
                updated = true;
            }
            if (!hostFirstName.equals(existingHost.getFirstName()) || !hostLastName.equals(existingHost.getLastName())) {
                existingHost.setFirstName(hostFirstName);
                existingHost.setLastName(hostLastName);
                updated = true;
            }
            if (!localNumber.equals(existingHost.getContactNumber()) || !callingCode.equals(existingHost.getDialCode())) {
                existingHost.setContactNumber(localNumber);
                existingHost.setDialCode(callingCode);
                existingHost.setCountryCode(parsed.countryCode());
                updated = true;
            }
            if (!existingHost.isContactVerified()) {
                existingHost.setContactVerified(true);
                updated = true;
            }
            if (!existingHost.isActive()) {
                existingHost.setActive(true);
                updated = true;
            }

            for (Role role : allRoles) {
                boolean hasRole = existingHost.getUserRoles().stream()
                        .anyMatch(ur -> ur.getRole().getName().equals(role.getName()));
                if (!hasRole) {
                    existingHost.getUserRoles().add(UserRole.builder().user(existingHost).role(role).build());
                    updated = true;
                }
            }

            if (updated) {
                userRepository.save(existingHost);
                log.info("DataInitializer: updated and verified HOST account '{}' with phone +{}{}",
                        hostEmail, callingCode, localNumber);
            } else {
                log.info("DataInitializer: HOST account '{}' (+{}{}) already exists and is up to date.",
                        hostEmail, callingCode, localNumber);
            }
            return;
        }

        User host = User.builder()
                .firstName(hostFirstName)
                .lastName(hostLastName)
                .email(hostEmail)
                .passwordHash(passwordEncoder.encode(hostPassword))
                .emailVerified(true)
                .contactNumber(localNumber)
                .dialCode(callingCode)
                .countryCode(parsed.countryCode())
                .authProvider(AuthProvider.EMAIL_PASSWORD)
                .contactVerified(true)
                .isActive(true)
                .build();

        for (Role role : allRoles) {
            UserRole userRole = UserRole.builder()
                    .user(host)
                    .role(role)
                    .build();
            host.getUserRoles().add(userRole);
        }

        userRepository.save(host);

        log.info("DataInitializer: HOST account created for {} {} ({})",
                hostFirstName, hostLastName, parsed.e164());
    }
}
