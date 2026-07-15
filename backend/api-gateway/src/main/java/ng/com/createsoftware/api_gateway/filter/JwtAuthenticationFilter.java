package ng.com.createsoftware.api_gateway.filter;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.api_gateway.constants.HeaderConstants;
import ng.com.createsoftware.api_gateway.security.JwtClaimsExtractor;
import ng.com.createsoftware.api_gateway.security.JwtUserDetails;
import ng.com.createsoftware.api_gateway.security.JwtUtils;
import org.apache.http.HttpHeaders;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter
        implements GlobalFilter, Ordered {

    private final JwtUtils jwtUtils;
    private final JwtClaimsExtractor claimsExtractor;

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        String path =
                exchange.getRequest()
                        .getURI()
                        .getPath();

        if (isPublicPath(path)) {

            return chain.filter(exchange);
        }

        String authHeader =
                exchange.getRequest()
                        .getHeaders()
                        .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            return unauthorized(exchange);
        }

        String token =
                authHeader.substring(7);

        if (!jwtUtils.isValid(token)) {

            return unauthorized(exchange);
        }

        Claims claims =
                jwtUtils.extractClaims(token);

        System.out.println("CLAIMS => " + claims);

        JwtUserDetails user =
                claimsExtractor.extract(claims);

        ServerHttpRequest request =
                exchange.getRequest()
                        .mutate()

                        .headers(headers -> {

                            headers.remove("X-User-Id");
                            headers.remove("X-Username");
                            headers.remove("X-Email");
                            headers.remove("X-Roles");

                            if (user.getUserId() != null) {

                                headers.add(
                                        HeaderConstants.USER_ID,
                                        String.valueOf(user.getUserId()));
                            }

                            if (user.getUsername() != null) {

                                headers.add(
                                        HeaderConstants.USERNAME,
                                        String.valueOf(user.getUsername()));
                            }

                            if (user.getEmail() != null) {

                                headers.add(
                                        HeaderConstants.EMAIL,
                                        String.valueOf(user.getEmail()));
                            }

                            if (user.getRoles() != null) {

                                headers.add(
                                        HeaderConstants.ROLES,
                                        String.valueOf(user.getRoles()));
                            }
                        })
                        .build();

        System.out.println("TOKEN = " + token);

        Claims claims1 = jwtUtils.extractClaims(token);

        System.out.println("CLAIMS = " + claims1);

        return chain.filter(
                exchange.mutate()
                        .request(request)
                        .build()
        );
    }

    @Override
    public int getOrder() {
        return -1;
    }

    private static final List<String> PUBLIC_PATHS = List.of(
            "/api/v1/auth/login",
            "/api/v1/auth/register",
            "/api/v1/auth/refresh-token",
            "/actuator/health"
    );

    private boolean isPublicPath(String path) {
        return PUBLIC_PATHS.contains(path);
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {

        exchange.getResponse()
                .setStatusCode(HttpStatus.UNAUTHORIZED);

        exchange.getResponse()
                .getHeaders()
                .setContentType(MediaType.APPLICATION_JSON);

        String response = """
        {
          "success": false,
          "message": "Unauthorized"
        }
        """;

        DataBuffer buffer = exchange.getResponse()
                .bufferFactory()
                .wrap(response.getBytes(StandardCharsets.UTF_8));

        return exchange.getResponse()
                .writeWith(Mono.just(buffer));
    }
}
