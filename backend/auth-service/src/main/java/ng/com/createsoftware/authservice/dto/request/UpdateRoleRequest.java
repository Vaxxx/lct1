package ng.com.createsoftware.authservice.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UpdateRoleRequest {

    private String name;

    private Set<String> permissions;
}
