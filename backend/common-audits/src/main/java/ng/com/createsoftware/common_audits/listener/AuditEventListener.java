package ng.com.createsoftware.common_audits.listener;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.common_audits.entity.AuditLog;
import ng.com.createsoftware.common_audits.repository.AuditLogRepository;
import ng.com.createsoftware.common_events.event.AuditEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditEventListener {

    private final AuditLogRepository repository;

     @EventListener
    public void handle(AuditEvent event) {

        repository.save(
                AuditLog.builder()
                        .action(event.getAction())
                        .performedBy(event.getPerformedBy())
                        .targetId(event.getTargetId())
                        .targetType(event.getTargetType())
                        .timestamp(event.getTimestamp())
                        .details(event.getDetails())
                        .build()
        );
    }
}
