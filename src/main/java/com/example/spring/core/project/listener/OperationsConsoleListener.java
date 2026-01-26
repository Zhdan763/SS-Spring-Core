package com.example.spring.core.project.listener;

import java.util.Map;
import java.util.Scanner;

public class OperationsConsoleListener {

    private final Scanner scanner;
    private final Map<Command, OperationCommand> commandMap;

    public OperationsConsoleListener(
            Scanner scanner,
            Map<Command, OperationCommand> commandMap
    ) {
        this.scanner = scanner;
        this.commandMap = commandMap;
    }


    public void listen() {
        while (true) {
            System.out.println("Please enter command:\n" +
                    "-ACCOUNT_CREATE\n" +
                    "-SHOW_ALL_USERS\n" +
                    "-ACCOUNT_CLOSE\n" +
                    "-ACCOUNT_WITHDRAW\n" +
                    "-ACCOUNT_DEPOSIT\n" +
                    "-ACCOUNT_TRANSFER\n" +
                    "-USER_CREATE\n");
            var commandString = scanner.nextLine();
            var commandEnum = Command.valueOf(commandString);
            var operation = commandMap.get(commandEnum);
            try {
                operation.execute();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }
    }


//    public void listenCommand() {
//        while (true) {
//            System.out.println("Please enter command:\n");
//            String nextCommand = scanner.nextLine();
//            if (nextCommand.equals("USER_CREATE")) {
//                System.out.println("Enter login:\n");
//                String login = scanner.nextLine();
//                var user = userService.createUser(login);
//                System.out.println("Account created: " + user.toString());
//            } else if (nextCommand.equals("SHOW_ALL_USERS")) {
//                System.out.println(userService.getAllUsers());
//            } else if (nextCommand.equals("ACCOUNT_CREATE")) {
//                System.out.println("Enter userId to create an account:\n");
//                int userId = scanner.nextInt();
//                var account = accountService.createAccount(userService.findById(userId));
//                var user = userService.findById(userId);
//                user.getAccountList().add(account);
//                System.out.println("Account for user with id=%s has been created: ".formatted(userId) + account.toString());
//
//            } else if (nextCommand.equals("ACCOUNT_CLOSE")) {
//                System.out.println("Enter accountId to close an account:\n");
//                int accountId = scanner.nextInt();
//                accountService.closeAccount(accountId);
//
//
//            } else if (nextCommand.equals("ACCOUNT_DEPOSIT")) {
//
//            } else if (nextCommand.equals(" ACCOUNT_TRANSFER")) {
//
//            } else if (nextCommand.equals("ACCOUNT_WITHDRAW")) {
//
//            }
//
//
//        }
//    }
}
