package ng.com.createsoftware.api_gateway.security;

import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class JwtClaimsExtractor {

    public JwtUserDetails extract(Claims claims) {

        Object rolesObj = claims.get("roles");

        List<String> roles =
                rolesObj instanceof List<?>
                        ? ((List<?>) rolesObj)
                        .stream()
                        .map(String::valueOf)
                        .toList()
                        : List.of();

        return JwtUserDetails.builder()
                .userId(null)
                .username(claims.getSubject())
                .email(claims.getSubject())
                .roles(roles)
                .build();
    }
}
