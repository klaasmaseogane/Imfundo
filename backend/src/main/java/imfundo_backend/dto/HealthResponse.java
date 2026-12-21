package imfundo_backend.dto;

public record HealthResponse(
        String application,
        String status,
        String message
) {
}
