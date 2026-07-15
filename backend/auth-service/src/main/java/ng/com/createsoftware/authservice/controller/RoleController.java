package ng.com.createsoftware.authservice.controller;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.authservice.dto.request.CreateRoleRequest;
import ng.com.createsoftware.authservice.dto.request.UpdateRoleRequest;
import ng.com.createsoftware.authservice.service.RoleService;
import ng.com.createsoftware.common_response.ResponseUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_CREATE')")
    public Object create(
            @RequestBody CreateRoleRequest request
    ) {

        return ResponseUtil.success(
                "Role created successfully",
                roleService.create(request)
        );
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_VIEW')")
    public Object getRoles() {
        return ResponseUtil.success(
                "Roles fetched successfully",
                roleService.getRoles()
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_VIEW')")
    public Object getRole(
            @PathVariable UUID id
    ) {

        return ResponseUtil.success(
                "Role fetched successfully",
                roleService.getRole(id)
        );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_UPDATE')")
    public Object update(
            @PathVariable UUID id,
            @RequestBody UpdateRoleRequest request
    ) {

        return ResponseUtil.success(
                "Role updated successfully",
                roleService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_DELETE')")
    public Object delete(
            @PathVariable UUID id
    ) {

        roleService.delete(id);

        return ResponseUtil.success(
                "Role deleted successfully",
                null
        );
    }
}
