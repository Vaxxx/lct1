package ng.com.createsoftware.common_audits.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue
    private UUID id;

    private String action;

    private String performedBy;

    private String targetId;

    private String targetType;

    private LocalDateTime timestamp;

    @Column(length = 2000)
    private String details;
}