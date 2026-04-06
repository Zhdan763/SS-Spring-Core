package com.example.spring.core.project.listener;

import com.example.spring.core.project.user.UserService;
import org.springframework.stereotype.Component;

@Component
public class ShowAllUsersCommand implements OperationCommand {
    private final UserService userService;

    public ShowAllUsersCommand(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println(userService.getAllUsers());
    }

    @Override
    public Command getCommand() {
        return Command.SHOW_ALL_USERS;
    }
}
