package com.helloworld.unit;

import com.helloworld.infrastructure.adapters.GreetingAdapter;
import com.helloworld.domain.entities.Greeting;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("GreetingAdapter Unit Tests")
class GreetingAdapterTest {
    private final GreetingAdapter greetingAdapter = new GreetingAdapter();

    @Test
    @DisplayName("Should return greeting with correct message")
    void testGetGreetingReturnsCorrectMessage() {
        // Act
        Greeting greeting = greetingAdapter.getGreeting();

        // Assert
        assertThat(greeting.getMessage()).isEqualTo("¡Hola Mundo!");
    }

    @Test
    @DisplayName("Should return greeting with timestamp")
    void testGetGreetingReturnsTimestamp() {
        // Act
        long beforeTime = System.currentTimeMillis();
        Greeting greeting = greetingAdapter.getGreeting();
        long afterTime = System.currentTimeMillis();

        // Assert
        assertThat(greeting.getTimestamp())
                .isGreaterThanOrEqualTo(beforeTime)
                .isLessThanOrEqualTo(afterTime);
    }

    @Test
    @DisplayName("Should return non-null greeting")
    void testGetGreetingReturnsNonNull() {
        // Act
        Greeting greeting = greetingAdapter.getGreeting();

        // Assert
        assertThat(greeting).isNotNull();
    }
}
