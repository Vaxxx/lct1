package ng.com.createsoftware.authservice.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ng.com.createsoftware.authservice.entity.Permission;
import ng.com.createsoftware.authservice.entity.Role;
import ng.com.createsoftware.authservice.entity.User;
import ng.com.createsoftware.authservice.enums.PermissionType;
import ng.com.createsoftware.authservice.enums.RoleType;
import ng.com.createsoftware.authservice.repository.PermissionRepository;
import ng.com.createsoftware.authservice.repository.RoleRepository;
import ng.com.createsoftware.authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.email}")
    private String adminEmail;

    @Value("${admin.password}")
    private String adminPassword;

    @Bean
    CommandLineRunner seedDatabase() {

        return args -> {

            seedPermissions();

            seedRoles();

            seedAdminUser();

            log.info("Database seeding completed successfully.");
        };
    }

    private void seedPermissions() {

        if (permissionRepository.count() > 0) {
            return;
        }

        List<Permission> permissions =
                Arrays.stream(PermissionType.values())
                        .map(permissionType ->
                                Permission.builder()
                                        .name(permissionType.name())
                                        .description(permissionType.name())
                                        .build())
                        .toList();

        permissionRepository.saveAll(permissions);

        log.info("Seeded {} permissions", permissions.size());
    }

    private void seedRoles() {

        if (roleRepository.count() > 0) {
            return;
        }

        Set<Permission> allPermissions =
                new HashSet<>(permissionRepository.findAll());

        Map<String, Permission> permissionMap =
                allPermissions.stream()
                        .collect(Collectors.toMap(
                                Permission::getName,
                                permission -> permission
                        ));

        Role superAdmin = Role.builder()
                .name(RoleType.SUPER_ADMIN.name())
                .permissions(allPermissions)
                .build();

        Role admin = Role.builder()
                .name(RoleType.ADMIN.name())
                .permissions(Set.of(
                        permissionMap.get(PermissionType.USER_CREATE.name()),
                        permissionMap.get(PermissionType.USER_UPDATE.name()),
                        permissionMap.get(PermissionType.USER_VIEW.name()),
                        permissionMap.get(PermissionType.ROLE_VIEW.name())
                ))
                .build();

        Role pastor = Role.builder()
                .name(RoleType.PASTOR.name())
                .permissions(Set.of(
                        permissionMap.get(PermissionType.EVENT_VIEW.name()),
                        permissionMap.get(PermissionType.EVENT_CREATE.name())
                ))
                .build();

        Role mediaTeam = Role.builder()
                .name(RoleType.MEDIA_TEAM.name())
                .permissions(Set.of(
                        permissionMap.get(PermissionType.MEDIA_UPLOAD.name()),
                        permissionMap.get(PermissionType.MEDIA_VIEW.name()),
                        permissionMap.get(PermissionType.MEDIA_DELETE.name())
                ))
                .build();

        Role finance = Role.builder()
                .name(RoleType.FINANCE.name())
                .permissions(Set.of(
                        permissionMap.get(PermissionType.DONATION_VIEW.name()),
                        permissionMap.get(PermissionType.DONATION_MANAGE.name())
                ))
                .build();

        Role member = Role.builder()
                .name(RoleType.MEMBER.name())
                .permissions(Set.of(
                        permissionMap.get(PermissionType.EVENT_VIEW.name())
                ))
                .build();

        roleRepository.saveAll(List.of(
                superAdmin,
                admin,
                pastor,
                mediaTeam,
                finance,
                member
        ));

        log.info("Seeded roles successfully");
    }

    private void seedAdminUser() {

//        String adminEmail = "admin@lct.com";

        if (userRepository.existsByEmail(adminEmail)) {
            return;
        }

        Role superAdminRole =
                roleRepository.findByName(RoleType.SUPER_ADMIN.name())
                        .orElseThrow();

        User admin = User.builder()
                .firstName("System")
                .lastName("Administrator")
                .email(adminEmail)
                .password(passwordEncoder.encode(adminPassword))
                .enabled(true)
                .accountLocked(false)
                .accountExpired(false)
                .credentialsExpired(false)
                .roles(Set.of(superAdminRole))
                .build();

        userRepository.save(admin);

        log.info("Default SUPER_ADMIN created");
    }
}