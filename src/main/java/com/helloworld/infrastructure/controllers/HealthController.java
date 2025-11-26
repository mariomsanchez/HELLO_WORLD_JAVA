package com.helloworld.infrastructure.controllers;

import com.helloworld.application.dto.HealthStatusDTO;
import com.helloworld.application.usecases.GetHealthUseCase;
import com.helloworld.domain.entities.HealthStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HealthController {
    private final GetHealthUseCase getHealthUseCase;

    @GetMapping("/health")
    public ResponseEntity<HealthStatusDTO> getHealth() {
        HealthStatus health = getHealthUseCase.execute();
        HealthStatusDTO dto = HealthStatusDTO.builder()
                .status(health.getStatus())
                .timestamp(health.getTimestamp())
                .build();
        return ResponseEntity.ok(dto);
    }
}
