package ng.com.createsoftware.common_audits.repository;

import ng.com.createsoftware.common_audits.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AuditLogRepository extends JpaRepository<AuditLog, UUID> {
}
