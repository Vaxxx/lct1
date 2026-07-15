package ng.com.createsoftware.authservice.mapper;

import ng.com.createsoftware.authservice.dto.response.UserResponse;
import ng.com.createsoftware.authservice.entity.Role;
import ng.com.createsoftware.authservice.entity.User;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .roles(
                        user.getRoles()
                                .stream()
                                .map(Role::getName)
                                .collect(Collectors.toSet())
                )
                .build();
    }
}