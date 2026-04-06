package com.example.spring.core.project.listener;

import com.example.spring.core.project.UserAccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class UserCreateCommand implements OperationCommand {
    private final Scanner scanner;
    private final UserAccountService userAccountService;

    public UserCreateCommand(Scanner scanner, UserAccountService userAccountService) {
        this.scanner = scanner;
        this.userAccountService = userAccountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter login:\n");
        String login = scanner.nextLine();
        var user = userAccountService.userCreate(login);
        System.out.println("User created: " + user.toString());
    }

    @Override
    public Command getCommand() {
        return Command.USER_CREATE;
    }


}
