package ng.com.createsoftware.authservice.mapper;

import ng.com.createsoftware.authservice.dto.response.PermissionResponse;
import ng.com.createsoftware.authservice.entity.Permission;
import org.springframework.stereotype.Component;

@Component
public class PermissionMapper {

    public PermissionResponse toResponse(
            Permission permission
    ) {

        return PermissionResponse.builder()
                .id(permission.getId())
                .name(permission.getName())
                .description(permission.getDescription())
                .build();
    }
}