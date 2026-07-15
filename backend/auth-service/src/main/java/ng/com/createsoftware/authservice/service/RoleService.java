package ng.com.createsoftware.authservice.service;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.authservice.dto.request.CreateRoleRequest;
import ng.com.createsoftware.authservice.dto.request.UpdateRoleRequest;
import ng.com.createsoftware.authservice.dto.response.RoleResponse;
import ng.com.createsoftware.authservice.entity.Permission;
import ng.com.createsoftware.authservice.entity.Role;
import ng.com.createsoftware.authservice.event.AuditEventPublisher;
import ng.com.createsoftware.authservice.mapper.RoleMapper;
import ng.com.createsoftware.authservice.repository.PermissionRepository;
import ng.com.createsoftware.authservice.repository.RoleRepository;
import ng.com.createsoftware.authservice.utils.SecurityUtils;
import ng.com.createsoftware.common_events.event.AuditEvent;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RoleMapper roleMapper;
    private final AuditEventPublisher auditPublisher;

    @Transactional
    public RoleResponse create(
            CreateRoleRequest request
    ) {

        if(roleRepository.existsByName(
                request.getName()
        )) {

            throw new RuntimeException(
                    "Role already exists"
            );
        }

        Set<Permission> permissions =
                request.getPermissions()
                        .stream()
                        .map(permissionName ->
                                permissionRepository
                                        .findByName(permissionName)
                                        .orElseThrow(
                                                () -> new RuntimeException(
                                                        "Permission not found: "
                                                                + permissionName
                                                )
                                        )
                        )
                        .collect(Collectors.toSet());

        Role role = Role.builder()
                .name(request.getName())
                .permissions(permissions)
                .build();

        roleRepository.save(role);
        auditPublisher.publish(
                AuditEvent.builder()
                        .action("ROLE_CREATED")
                        .performedBy(SecurityUtils.currentUsername())
                        .targetId(role.getId().toString())
                        .targetType("ROLE")
                        .details("Role: " + role.getName())
                        .timestamp(LocalDateTime.now())
                        .build()
        );

        return roleMapper.toResponse(role);
    }

    @Transactional(readOnly = true)
    public List<RoleResponse> getRoles() {

        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public RoleResponse getRole(UUID id) {

        Role role =
                roleRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Role not found"
                                )
                        );

        return roleMapper.toResponse(role);
    }

    public RoleResponse update(
            UUID id,
            UpdateRoleRequest request
    ) {

        Role role =
                roleRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Role not found"
                                )
                        );

        if (request.getName() != null &&
                !request.getName().isBlank()) {

            role.setName(request.getName());
        }

        if (request.getPermissions() != null) {

            Set<Permission> permissions =
                    request.getPermissions()
                            .stream()
                            .map(permissionName ->
                                    permissionRepository
                                            .findByName(permissionName)
                                            .orElseThrow(
                                                    () -> new RuntimeException(
                                                            "Permission not found: "
                                                                    + permissionName
                                                    )
                                            )
                            )
                            .collect(Collectors.toSet());


            role.setPermissions(permissions);
        }

        roleRepository.save(role);

        return roleMapper.toResponse(role);
    }

    public void delete(UUID id) {

        Role role =
                roleRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Role not found"
                                )
                        );

        Set<String> protectedRoles =
                Set.of(
                        "SUPER_ADMIN",
                        "ADMIN",
                        "MEMBER"
                );

        if (protectedRoles.contains(
                role.getName()
        )) {

            throw new RuntimeException(
                    "System roles cannot be deleted"
            );
        }

        roleRepository.delete(role);
    }
}
