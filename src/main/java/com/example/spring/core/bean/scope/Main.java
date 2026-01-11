package com.example.spring.core.bean.scope;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context
                = new AnnotationConfigApplicationContext("com.example.spring.core.bean.scope");

        JobRunner jobRunner = context.getBean(JobRunner.class);
        jobRunner.runOnce();
        jobRunner.runOnce();
    }
}
