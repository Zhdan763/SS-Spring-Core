package com.example.spring.core.project.listener;

import com.example.spring.core.project.user.User;
import com.example.spring.core.project.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class UserCreateCommand implements OperationCommand {
    private final Scanner scanner;
    private final UserService userService;

    public UserCreateCommand(Scanner scanner, UserService userService) {
        this.scanner = scanner;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter login:\n");
        String login = scanner.nextLine();
        checkLogin(login);
        var user = userService.createUser(login);
        System.out.println("User created: " + user.toString());

    }

    @Override
    public Command getCommand() {
        return Command.USER_CREATE;
    }

    public void checkLogin(String login) {
        var users = userService.getAllUsers();
        for (User user : users
        ) {
            if (user.getLogin().equals(login)) {
                throw new IllegalArgumentException("User with name: %s already exists.".formatted(login));
            }
        }
    }
}
