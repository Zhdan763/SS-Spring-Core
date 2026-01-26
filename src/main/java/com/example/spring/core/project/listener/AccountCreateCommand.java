package com.example.spring.core.project.listener;

import com.example.spring.core.project.account.AccountService;
import com.example.spring.core.project.user.User;
import com.example.spring.core.project.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountCreateCommand implements OperationCommand {
    private final Scanner scanner;
    private final UserService userService;
    private final AccountService accountService;

    public AccountCreateCommand(Scanner scanner, UserService userService, AccountService accountService) {
        this.scanner = scanner;
        this.userService = userService;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter user id to create an account:\n");
        int userId = Integer.parseInt(scanner.nextLine());
        var user = checkId(userId);
        var account = accountService.createAccount(user);
        user.getAccountList().add(account);
        System.out.println("Account for user with id=%s has been created: ".formatted(userId) + account.toString());
    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_CREATE;
    }

    public User checkId(int id) {
        var user = userService.findById(id);
        if (user == null) {
            throw new IllegalArgumentException("User with id: %d not found".formatted(id));
        } else return user;
    }
}
