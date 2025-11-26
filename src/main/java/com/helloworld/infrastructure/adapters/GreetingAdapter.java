package com.helloworld.infrastructure.adapters;

import com.helloworld.domain.entities.Greeting;
import com.helloworld.domain.ports.GreetingServicePort;
import org.springframework.stereotype.Component;

@Component
public class GreetingAdapter implements GreetingServicePort {
    @Override
    public Greeting getGreeting() {
        return new Greeting("¡Hola Mundo!", System.currentTimeMillis());
    }
}
