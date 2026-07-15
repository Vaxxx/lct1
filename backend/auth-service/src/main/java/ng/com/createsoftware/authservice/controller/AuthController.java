package ng.com.createsoftware.authservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.authservice.dto.request.LoginRequest;
import ng.com.createsoftware.authservice.dto.request.LogoutRequest;
import ng.com.createsoftware.authservice.dto.request.RefreshTokenRequest;
import ng.com.createsoftware.authservice.dto.request.RegisterRequest;
import ng.com.createsoftware.authservice.service.AuthService;
import ng.com.createsoftware.common_response.ResponseUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public Object register(
            @Valid @RequestBody RegisterRequest request
    ) {

        return ResponseUtil.success(
                "Registration successful",
                authService.register(request)
        );
    }

    @PostMapping("/login")
    public Object login(
            @Valid @RequestBody LoginRequest request
    ) {

        return ResponseUtil.success(
                "Login successful",
                authService.login(request)
        );
    }

    @PostMapping("/refresh")
    public Object refresh(
            @RequestBody RefreshTokenRequest request
    ) {

        return ResponseUtil.success(
                "Token refreshed",
                authService.refreshToken(request)
        );
    }


    @PostMapping("/logout")
    public Object logout(
            @RequestBody LogoutRequest request
    ) {

        authService.logout(request);

        return ResponseUtil.success(
                "Logout successful",
                null
        );
    }

    @GetMapping("/me")
    public Object me(
            Authentication authentication
    ) {

        return ResponseUtil.success(
                "Current user fetched successfully",
                authService.me(authentication)
        );
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Object getUsers() {

        return ResponseUtil.success(
                "Users fetched successfully",
                authService.getUsers()
        );
    }
}