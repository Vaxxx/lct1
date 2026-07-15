package ng.com.createsoftware.authservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.authservice.dto.request.AssignRoleRequest;
import ng.com.createsoftware.authservice.dto.request.ResetPasswordRequest;
import ng.com.createsoftware.authservice.service.UserService;
import ng.com.createsoftware.common_response.ResponseUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth/admin/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public Object getUsers() {

        return ResponseUtil.success(
                "Users fetched successfully",
                userService.getUsers()
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('USER_VIEW')")
    public Object getUser(
            @PathVariable UUID id
    ) {

        return ResponseUtil.success(
                "User fetched successfully",
                userService.getUser(id)
        );
    }

    @PostMapping("/{id}/roles")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public Object assignRole(
            @PathVariable UUID id,
            @Valid @RequestBody AssignRoleRequest request
    ) {

        return ResponseUtil.success(
                "Role assigned successfully",
                userService.assignRole(id, request)
        );
    }

    @DeleteMapping("/{id}/roles/{roleName}")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public Object removeRole(
            @PathVariable UUID id,
            @PathVariable String roleName
    ) {

        return ResponseUtil.success(
                "Role removed successfully",
                userService.removeRole(id, roleName)
        );
    }

    @PatchMapping("/{id}/enable")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public Object enableUser(
            @PathVariable UUID id
    ) {

        userService.enable(id);

        return ResponseUtil.success(
                "User enabled successfully",
                null
        );
    }

    @PatchMapping("/{id}/disable")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public Object disableUser(
            @PathVariable UUID id
    ) {

        userService.disable(id);

        return ResponseUtil.success(
                "User disabled successfully",
                null
        );
    }

    @PatchMapping("/{id}/lock")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public Object lockUser(
            @PathVariable UUID id
    ) {

        userService.lock(id);

        return ResponseUtil.success(
                "User locked successfully",
                null
        );
    }

    @PatchMapping("/{id}/unlock")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public Object unlockUser(
            @PathVariable UUID id
    ) {

        userService.unlock(id);

        return ResponseUtil.success(
                "User unlocked successfully",
                null
        );
    }

    @PostMapping("/{id}/reset-password")
//    @PreAuthorize("hasAuthority('USER_UPDATE')")
    @PreAuthorize("hasAuthority('USER_PASSWORD_RESET')")
    public Object resetPassword(
            @PathVariable UUID id,
            @Valid @RequestBody ResetPasswordRequest request
    ) {

        userService.resetPassword(id, request);

        return ResponseUtil.success(
                "Password reset successfully",
                null
        );
    }
}