package com.example.spring.core.lifecycle;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.spring.core.lifecycle");

        AppLogger appLogger = context.getBean(AppLogger.class);
        AppLogger appLogger2 = context.getBean(AppLogger.class);

        OperationContext operationContext = context.getBean(OperationContext.class);
        OperationContext operationContext2 = context.getBean(OperationContext.class);
        OperationContext operationContext3 = context.getBean(OperationContext.class);

        context.close();
    }
}
