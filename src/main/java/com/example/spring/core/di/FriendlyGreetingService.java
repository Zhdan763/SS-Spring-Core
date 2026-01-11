package com.example.spring.core.di;

import org.springframework.stereotype.Service;

@Service
public class FriendlyGreetingService implements GreetingService {

    @Override
    public String greet(String name) {
        return String.format("Привет, %s!", name);
    }
}
