package imfundo_backend.controller;

import imfundo_backend.dto.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public HealthResponse checkHealth() {
        return new HealthResponse(
                "Imfundo",
                "UP",
                "Imfundo backend is running successfully"
        );
    }
}
