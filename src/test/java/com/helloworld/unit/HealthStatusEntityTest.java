package com.helloworld.unit;

import com.helloworld.domain.entities.HealthStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("HealthStatus Entity Unit Tests")
class HealthStatusEntityTest {

    @Test
    @DisplayName("Should create health status with status and timestamp")
    void testCreateHealthStatus() {
        // Arrange
        String status = "healthy";
        long timestamp = 1234567890L;

        // Act
        HealthStatus healthStatus = new HealthStatus(status, timestamp);

        // Assert
        assertThat(healthStatus.getStatus()).isEqualTo(status);
        assertThat(healthStatus.getTimestamp()).isEqualTo(timestamp);
    }

    @Test
    @DisplayName("Should create health status with no-arg constructor")
    void testCreateHealthStatusNoArg() {
        // Act
        HealthStatus healthStatus = new HealthStatus();

        // Assert
        assertThat(healthStatus).isNotNull();
    }

    @Test
    @DisplayName("Should return correct status")
    void testGetStatus() {
        // Arrange
        HealthStatus healthStatus = new HealthStatus("healthy", 1000L);

        // Act
        String status = healthStatus.getStatus();

        // Assert
        assertThat(status).isEqualTo("healthy");
    }
}
