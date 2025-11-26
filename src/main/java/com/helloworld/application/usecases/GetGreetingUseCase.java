package com.helloworld.application.usecases;

import com.helloworld.domain.entities.Greeting;
import com.helloworld.domain.ports.GreetingServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetGreetingUseCase {
    private final GreetingServicePort greetingServicePort;

    public Greeting execute() {
        return greetingServicePort.getGreeting();
    }
}
