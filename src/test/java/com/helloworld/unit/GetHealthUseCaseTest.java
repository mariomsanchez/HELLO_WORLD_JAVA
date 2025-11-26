package com.helloworld.unit;

import com.helloworld.application.usecases.GetHealthUseCase;
import com.helloworld.domain.entities.HealthStatus;
import com.helloworld.domain.ports.HealthServicePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@DisplayName("GetHealthUseCase Unit Tests")
class GetHealthUseCaseTest {
    @Mock
    private HealthServicePort healthServicePort;
    
    private GetHealthUseCase getHealthUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        getHealthUseCase = new GetHealthUseCase(healthServicePort);
    }

    @Test
    @DisplayName("Should return healthy status")
    void testExecuteReturnsHealthStatus() {
        // Arrange
        HealthStatus expectedHealth = new HealthStatus("healthy", System.currentTimeMillis());
        when(healthServicePort.getHealth()).thenReturn(expectedHealth);

        // Act
        HealthStatus result = getHealthUseCase.execute();

        // Assert
        assertThat(result)
                .isNotNull()
                .hasFieldOrPropertyWithValue("status", "healthy");
    }

    @Test
    @DisplayName("Should return health with timestamp")
    void testExecuteReturnsHealthWithTimestamp() {
        // Arrange
        long timestamp = System.currentTimeMillis();
        HealthStatus expectedHealth = new HealthStatus("healthy", timestamp);
        when(healthServicePort.getHealth()).thenReturn(expectedHealth);

        // Act
        HealthStatus result = getHealthUseCase.execute();

        // Assert
        assertThat(result.getTimestamp()).isEqualTo(timestamp);
    }

    @Test
    @DisplayName("Should call health service port")
    void testExecuteCallsServicePort() {
        // Arrange
        HealthStatus health = new HealthStatus("healthy", System.currentTimeMillis());
        when(healthServicePort.getHealth()).thenReturn(health);

        // Act
        getHealthUseCase.execute();

        // Assert
        org.mockito.Mockito.verify(healthServicePort).getHealth();
    }
}
