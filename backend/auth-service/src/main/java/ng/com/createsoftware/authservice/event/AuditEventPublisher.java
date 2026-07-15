package ng.com.createsoftware.authservice.event;

import lombok.RequiredArgsConstructor;
import ng.com.createsoftware.common_events.event.AuditEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditEventPublisher {

    private final ApplicationEventPublisher publisher;

    public void publish(AuditEvent event) {
        publisher.publishEvent(event);
    }
}