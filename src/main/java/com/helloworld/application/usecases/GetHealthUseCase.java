package com.helloworld.application.usecases;

import com.helloworld.domain.entities.HealthStatus;
import com.helloworld.domain.ports.HealthServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetHealthUseCase {
    private final HealthServicePort healthServicePort;

    public HealthStatus execute() {
        return healthServicePort.getHealth();
    }
}
