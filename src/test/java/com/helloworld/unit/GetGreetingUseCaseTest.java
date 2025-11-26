package com.helloworld.unit;

import com.helloworld.application.usecases.GetGreetingUseCase;
import com.helloworld.domain.entities.Greeting;
import com.helloworld.domain.ports.GreetingServicePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@DisplayName("GetGreetingUseCase Unit Tests")
class GetGreetingUseCaseTest {
    @Mock
    private GreetingServicePort greetingServicePort;
    
    private GetGreetingUseCase getGreetingUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        getGreetingUseCase = new GetGreetingUseCase(greetingServicePort);
    }

    @Test
    @DisplayName("Should return greeting message")
    void testExecuteReturnsGreeting() {
        // Arrange
        Greeting expectedGreeting = new Greeting("¡Hola Mundo!", System.currentTimeMillis());
        when(greetingServicePort.getGreeting()).thenReturn(expectedGreeting);

        // Act
        Greeting result = getGreetingUseCase.execute();

        // Assert
        assertThat(result)
                .isNotNull()
                .hasFieldOrPropertyWithValue("message", "¡Hola Mundo!");
    }

    @Test
    @DisplayName("Should return greeting with timestamp")
    void testExecuteReturnsGreetingWithTimestamp() {
        // Arrange
        long timestamp = System.currentTimeMillis();
        Greeting expectedGreeting = new Greeting("¡Hola Mundo!", timestamp);
        when(greetingServicePort.getGreeting()).thenReturn(expectedGreeting);

        // Act
        Greeting result = getGreetingUseCase.execute();

        // Assert
        assertThat(result.getTimestamp()).isEqualTo(timestamp);
    }

    @Test
    @DisplayName("Should call greeting service port")
    void testExecuteCallsServicePort() {
        // Arrange
        Greeting greeting = new Greeting("¡Hola Mundo!", System.currentTimeMillis());
        when(greetingServicePort.getGreeting()).thenReturn(greeting);

        // Act
        getGreetingUseCase.execute();

        // Assert
        org.mockito.Mockito.verify(greetingServicePort).getGreeting();
    }
}
