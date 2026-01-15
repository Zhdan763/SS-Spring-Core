package com.example.spring.core.property;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.spring.core.property");
        PlannerService plannerService = context.getBean(PlannerService.class);
        plannerService.printConfig();
    }
}
