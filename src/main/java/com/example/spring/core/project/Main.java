package com.example.spring.core.project;

import com.example.spring.core.project.listener.OperationsConsoleListener;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.spring.core.project");
        context.getBean(OperationsConsoleListener.class).listen();
    }
}
