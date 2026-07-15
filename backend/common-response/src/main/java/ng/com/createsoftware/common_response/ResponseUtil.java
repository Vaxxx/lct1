package ng.com.createsoftware.common_response;

import java.time.LocalDateTime;

public class ResponseUtil {

    public static <T> ApiResponse<T> success(
            String message,
            T data
    ) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ApiResponse<Object> success(String message) {
        return success(message, null);
    }
}
