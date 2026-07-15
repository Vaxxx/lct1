package ng.com.createsoftware.common_events.event;

public record UserCreatedEvent(
        Long userId,
        String email
) {}