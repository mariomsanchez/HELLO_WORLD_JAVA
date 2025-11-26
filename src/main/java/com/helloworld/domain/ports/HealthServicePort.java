package com.helloworld.domain.ports;

import com.helloworld.domain.entities.HealthStatus;

public interface HealthServicePort {
    HealthStatus getHealth();
}
