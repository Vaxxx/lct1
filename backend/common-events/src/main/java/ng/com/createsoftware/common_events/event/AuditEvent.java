package ng.com.createsoftware.common_events.event;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditEvent {

    private String action;

    private String performedBy;

    private String targetId;

    private String targetType;

    private LocalDateTime timestamp;

    private String details;
}
