package com.helloworld.infrastructure.controllers;

import com.helloworld.application.dto.GreetingDTO;
import com.helloworld.application.usecases.GetGreetingUseCase;
import com.helloworld.domain.entities.Greeting;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class GreetingController {
    private final GetGreetingUseCase getGreetingUseCase;

    @GetMapping("/")
    public ResponseEntity<GreetingDTO> getGreeting() {
        Greeting greeting = getGreetingUseCase.execute();
        GreetingDTO dto = GreetingDTO.builder()
                .message(greeting.getMessage())
                .timestamp(greeting.getTimestamp())
                .build();
        return ResponseEntity.ok(dto);
    }
}
