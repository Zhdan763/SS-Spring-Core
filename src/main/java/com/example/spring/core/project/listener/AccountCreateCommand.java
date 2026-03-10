package com.example.spring.core.project.listener;

import com.example.spring.core.project.UserAccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountCreateCommand implements OperationCommand {
    private final Scanner scanner;
    private final UserAccountService userAccountService;

    public AccountCreateCommand(Scanner scanner, UserAccountService userAccountService) {
        this.scanner = scanner;
        this.userAccountService = userAccountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter user id to create an account:\n");
        int userId = Integer.parseInt(scanner.nextLine());
        var account = userAccountService.accountCreate(userId);
        System.out.println("Account for user with id=%s has been created: ".formatted(userId) + account.toString());
    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_CREATE;
    }


}
