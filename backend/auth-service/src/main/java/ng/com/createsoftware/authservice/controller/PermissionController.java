package ng.com.createsoftware.authservice.controller;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.authservice.service.PermissionService;
import ng.com.createsoftware.common_response.ResponseUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth/permissions")
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionService permissionService;

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_VIEW')")
    public Object getAll() {

        return ResponseUtil.success(
                "Permissions fetched successfully",
                permissionService.getAll()
        );
    }
}
