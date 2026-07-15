package ng.com.createsoftware.authservice.dto.response;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.UUID;


@Getter
@Setter
@Builder
public class RoleResponse {

    private UUID id;

    private String name;

    private Set<String> permissions;
}
