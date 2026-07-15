package ng.com.createsoftware.authservice.service;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.authservice.dto.request.LoginRequest;
import ng.com.createsoftware.authservice.dto.request.LogoutRequest;
import ng.com.createsoftware.authservice.dto.request.RefreshTokenRequest;
import ng.com.createsoftware.authservice.dto.request.RegisterRequest;
import ng.com.createsoftware.authservice.dto.response.AuthResponse;
import ng.com.createsoftware.authservice.dto.response.UserResponse;
import ng.com.createsoftware.authservice.entity.RefreshToken;
import ng.com.createsoftware.authservice.entity.Role;
import ng.com.createsoftware.authservice.entity.User;
import ng.com.createsoftware.authservice.enums.RoleType;
import ng.com.createsoftware.authservice.mapper.UserMapper;
import ng.com.createsoftware.authservice.repository.RefreshTokenRepository;
import ng.com.createsoftware.authservice.repository.RoleRepository;
import ng.com.createsoftware.authservice.repository.UserRepository;
import ng.com.createsoftware.authservice.security.JwtProperties;
import ng.com.createsoftware.authservice.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RefreshTokenRepository refreshTokenRepository;

    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;
    private final JwtProperties jwtProperties;

    private final UserMapper userMapper;

    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role memberRole =
                roleRepository.findByName(RoleType.MEMBER.name())
                        .orElseThrow();

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .enabled(true)
                .roles(Set.of(memberRole))
                .build();

        userRepository.save(user);

        return buildAuthResponse(user);
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user =
                userRepository.findByEmail(request.getEmail())
                        .orElseThrow();

        return buildAuthResponse(user);
    }

    public AuthResponse refreshToken(
            RefreshTokenRequest request
    ) {

        RefreshToken refreshToken =
                refreshTokenRepository
                        .findByToken(request.getRefreshToken())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Refresh token not found"
                                )
                        );

        if (refreshToken.isRevoked()) {
            throw new RuntimeException("Token revoked");
        }

        if (refreshToken.getExpiryDate()
                .isBefore(Instant.now())) {

            throw new RuntimeException("Token expired");
        }

        User user = refreshToken.getUser();

        String accessToken =
                jwtService.generateAccessToken(user);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .expiresIn(jwtProperties.getExpiration())
                .user(userMapper.toResponse(user))
                .build();
    }

    private AuthResponse buildAuthResponse(User user) {

        refreshTokenRepository.deleteAll(
                refreshTokenRepository.findByUser(user)
        );

        String accessToken =
                jwtService.generateAccessToken(user);

        String refreshTokenValue =
                jwtService.generateRefreshToken(user);

        RefreshToken refreshToken =
                RefreshToken.builder()
                        .token(refreshTokenValue)
                        .user(user)
                        .revoked(false)
                        .expiryDate(
                                Instant.now()
                                        .plusMillis(
                                                jwtProperties
                                                        .getRefreshExpiration()
                                        )
                        )
                        .build();

        refreshTokenRepository.save(refreshToken);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshTokenValue)
                .tokenType("Bearer")
                .expiresIn(jwtProperties.getExpiration())
                .user(userMapper.toResponse(user))
                .build();
    }


    @Transactional
    public void logout(LogoutRequest request) {

        RefreshToken refreshToken =
                refreshTokenRepository
                        .findByToken(request.getRefreshToken())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Refresh token not found"
                                )
                        );

        refreshToken.setRevoked(true);

        refreshTokenRepository.save(refreshToken);
    }

    @Transactional(readOnly = true)
    public UserResponse me(Authentication authentication) {

        String email = authentication.getName();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );

        return userMapper.toResponse(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }
}