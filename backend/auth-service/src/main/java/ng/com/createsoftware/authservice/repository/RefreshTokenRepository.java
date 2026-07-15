package ng.com.createsoftware.authservice.repository;

import ng.com.createsoftware.authservice.entity.RefreshToken;
import ng.com.createsoftware.authservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {
    Optional<RefreshToken> findByToken(String token);
    List<RefreshToken> findByUser(User user);
}
