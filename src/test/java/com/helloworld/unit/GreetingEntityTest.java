package com.helloworld.unit;

import com.helloworld.infrastructure.adapters.HealthAdapter;
import com.helloworld.domain.entities.HealthStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("HealthAdapter Unit Tests")
class HealthAdapterTest {
    private final HealthAdapter healthAdapter = new HealthAdapter();

    @Test
    @DisplayName("Should return health status healthy")
    void testGetHealthReturnsHealthyStatus() {
        // Act
        HealthStatus health = healthAdapter.getHealth();

        // Assert
        assertThat(health.getStatus()).isEqualTo("healthy");
    }

    @Test
    @DisplayName("Should return health with timestamp")
    void testGetHealthReturnsTimestamp() {
        // Act
        long beforeTime = System.currentTimeMillis();
        HealthStatus health = healthAdapter.getHealth();
        long afterTime = System.currentTimeMillis();

        // Assert
        assertThat(health.getTimestamp())
                .isGreaterThanOrEqualTo(beforeTime)
                .isLessThanOrEqualTo(afterTime);
    }

    @Test
    @DisplayName("Should return non-null health status")
    void testGetHealthReturnsNonNull() {
        // Act
        HealthStatus health = healthAdapter.getHealth();

        // Assert
        assertThat(health).isNotNull();
    }
}
