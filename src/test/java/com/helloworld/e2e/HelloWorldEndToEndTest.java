package com.helloworld.e2e;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DisplayName("End-to-End Tests")
class HelloWorldEndToEndTest {
    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("E2E: Full greeting flow should work")
    void testFullGreetingFlow() {
        // Act
        ResponseEntity<String> response = restTemplate.getForEntity("/", String.class);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("¡Hola Mundo!");
    }

    @Test
    @DisplayName("E2E: Full health check flow should work")
    void testFullHealthCheckFlow() {
        // Act
        ResponseEntity<String> response = restTemplate.getForEntity("/health", String.class);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("healthy");
    }
}
