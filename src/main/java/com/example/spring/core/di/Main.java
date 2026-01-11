package com.example.spring.core.di;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);

        GreetingPrinterConstructor greetingPrinterConstructor = context.getBean(GreetingPrinterConstructor.class);
        greetingPrinterConstructor.print("Constructor");

        GreetingPrinterField greetingPrinterField = context.getBean(GreetingPrinterField.class);
        greetingPrinterField.print("Field");

        GreetingPrinterSetter greetingPrinterSetter = context.getBean(GreetingPrinterSetter.class);
        greetingPrinterSetter.print("Setter");

    }
}
