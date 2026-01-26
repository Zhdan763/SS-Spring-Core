package com.example.spring.core.project;


import com.example.spring.core.project.account.AccountService;
import com.example.spring.core.project.listener.Command;
import com.example.spring.core.project.listener.OperationCommand;
import com.example.spring.core.project.listener.OperationsConsoleListener;
import com.example.spring.core.project.user.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

@org.springframework.context.annotation.Configuration
@PropertySource("classpath:application.properties")
public class Configuration {

    @Bean
    public Scanner scanner() {
        return new Scanner(System.in);
    }

    @Bean
    public OperationsConsoleListener operationsConsoleListener(
            Scanner scanner,
            List<OperationCommand> commandList
    ) {
        Map<Command, OperationCommand> commandMap = commandList.stream()
                .collect(Collectors.toMap(
                        OperationCommand::getCommand,
                        operationCommand -> operationCommand
                ));


        return new OperationsConsoleListener(scanner, commandMap);
    }

    @Bean
    public UserService userService(
            AccountService accountService
    ) {
        return new UserService(accountService);
    }

    @Bean
    public AccountService accountService(

    ) {
        return new AccountService();
    }
}
