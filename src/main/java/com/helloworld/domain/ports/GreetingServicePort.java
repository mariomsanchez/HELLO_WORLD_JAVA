package com.helloworld.domain.ports;

import com.helloworld.domain.entities.Greeting;

public interface GreetingServicePort {
    Greeting getGreeting();
}
