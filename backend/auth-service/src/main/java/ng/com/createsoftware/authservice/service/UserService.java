package ng.com.createsoftware.authservice.service;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.authservice.dto.request.AssignRoleRequest;
import ng.com.createsoftware.authservice.dto.request.ResetPasswordRequest;
import ng.com.createsoftware.authservice.dto.response.UserResponse;
import ng.com.createsoftware.authservice.entity.Role;
import ng.com.createsoftware.authservice.entity.User;
import ng.com.createsoftware.authservice.event.AuditEventPublisher;
import ng.com.createsoftware.authservice.mapper.UserMapper;
import ng.com.createsoftware.authservice.repository.RoleRepository;
import ng.com.createsoftware.authservice.repository.UserRepository;
import ng.com.createsoftware.common_events.event.AuditEvent;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final AuditEventPublisher auditEventPublisher;

    @Transactional(readOnly = true)
    public List<UserResponse> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse getUser(UUID id) {
        User user =
                userRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );
        return userMapper.toResponse(user);
    }

    public UserResponse assignRole(
            UUID userId,
            AssignRoleRequest request
    ) {
        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );
        Role role =
                roleRepository.findByName(
                                request.getRoleName()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Role not found"
                                )
                        );

        user.getRoles().add(role);
        userRepository.save(user);

        auditEventPublisher.publish(
                AuditEvent.builder()
                        .action("ROLE_ASSIGNED")
                        .performedBy("SYSTEM")
                        .targetId(user.getId().toString())
                        .targetType("USER")
                        .details(request.getRoleName())
                        .timestamp(LocalDateTime.now())
                        .build()
        );

        return userMapper.toResponse(user);
    }

    public UserResponse removeRole(
            UUID userId,
            String roleName
    ) {
        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );
        user.getRoles()
                .removeIf(role ->
                        role.getName()
                                .equals(roleName));
        userRepository.save(user);
        return userMapper.toResponse(user);
    }

    public void disable(UUID userId) {
        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );
        user.setEnabled(false);
        userRepository.save(user);
    }

    public void enable(UUID userId) {
        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );
        user.setEnabled(true);
        userRepository.save(user);
    }

    public void lock(UUID userId) {
        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );
        user.setAccountLocked(true);
        userRepository.save(user);
    }

    public void unlock(UUID userId) {
        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );
        user.setAccountLocked(false);
        userRepository.save(user);
    }

    public void resetPassword(
            UUID userId,
            ResetPasswordRequest request
    ) {
        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );
        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()
                )
        );
        userRepository.save(user);
    }
}
