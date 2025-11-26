package com.helloworld.infrastructure.adapters;

import com.helloworld.domain.entities.HealthStatus;
import com.helloworld.domain.ports.HealthServicePort;
import org.springframework.stereotype.Component;

@Component
public class HealthAdapter implements HealthServicePort {
    @Override
    public HealthStatus getHealth() {
        return new HealthStatus("healthy", System.currentTimeMillis());
    }
}
