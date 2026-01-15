package com.example.spring.core.aop;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.spring.core.aop");

        UserService userService = context.getBean(UserService.class);
        userService.updateName(1L, "andrey");
//        userService.updateName(1L,  null);
        userService.updateName(null, "Ivan");
    }
}
