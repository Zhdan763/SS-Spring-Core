package com.example.spring.core.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class GreetingPrinterField {

    @Autowired
    private GreetingService greetingService;

    public void print(String name) {
        System.out.println(greetingService.greet(name));
    }
}
