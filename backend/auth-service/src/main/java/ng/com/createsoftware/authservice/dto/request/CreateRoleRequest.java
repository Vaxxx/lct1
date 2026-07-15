package ng.com.createsoftware.authservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class CreateRoleRequest {

    @NotBlank
    private String name;

    private Set<String> permissions;
}
