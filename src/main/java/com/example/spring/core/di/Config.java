package com.example.spring.core.di;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("com.example.spring.core.di")
public class Config {

    @Bean
    @Primary
    public FormalGreetingService formalGreetingService() {
        return new FormalGreetingService();
    }

    @Bean
    public FriendlyGreetingService friendlyGreetingService() {
        return new FriendlyGreetingService();
    }

    @Bean
    public GreetingPrinterConstructor greetingPrinterConstructor(GreetingService greetingService) {
        return new GreetingPrinterConstructor(greetingService);
    }
}
