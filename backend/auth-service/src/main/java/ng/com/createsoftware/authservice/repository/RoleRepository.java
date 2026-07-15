package ng.com.createsoftware.authservice.repository;

import ng.com.createsoftware.authservice.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RoleRepository extends JpaRepository<Role, UUID> {
    Optional<Role> findByName(String name);

    boolean existsByName(String name);

    Optional<Role> findById(UUID id);
}
