package com.example.spring.core.project;

import com.example.spring.core.project.account.AccountService;
import com.example.spring.core.project.listener.OperationsConsoleListener;
import com.example.spring.core.project.user.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;



public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.spring.core.project");
//        context.getBean(OperationsConsoleListener.class).listenCommand();
//        UserService userService = context.getBean(UserService.class);
//        userService.createUser("Andrey");
//        System.out.println(userService.findById(1));
//        AccountService accountService= context.getBean(AccountService.class);
//        accountService.deposit(1, 1000);
//        System.out.println(userService.findById(1));

        context.getBean(OperationsConsoleListener.class).listen();
    }
}
