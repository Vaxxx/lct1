package ng.com.createsoftware.authservice.mapper;

import ng.com.createsoftware.authservice.dto.response.RoleResponse;
import ng.com.createsoftware.authservice.entity.Permission;
import ng.com.createsoftware.authservice.entity.Role;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class RoleMapper {

    public RoleResponse toResponse(Role role) {

        return RoleResponse.builder()
                .id(role.getId())
                .name(role.getName())
                .permissions(
                        role.getPermissions()
                                .stream()
                                .map(Permission::getName)
                                .collect(Collectors.toSet())
                )
                .build();
    }
}
