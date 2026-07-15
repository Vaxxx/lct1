package ng.com.createsoftware.api_gateway.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class JwtUserDetails {

    private Long userId;

    private String username;

    private String email;

    private List<String> roles;
}
