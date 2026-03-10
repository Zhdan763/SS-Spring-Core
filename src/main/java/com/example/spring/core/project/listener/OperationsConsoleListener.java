package com.example.spring.core.project.listener;

import com.example.spring.core.project.exceptions.ExitCommand;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

@Component
public class OperationsConsoleListener {

    private final Scanner scanner;
    private final Map<Command, OperationCommand> commandMap;

    public OperationsConsoleListener(
            Scanner scanner,
            List<OperationCommand> commandList
    ) {
        this.scanner = scanner;
        this.commandMap = commandList.stream()
                .collect(Collectors.toMap(
                        OperationCommand::getCommand,
                        operationCommand -> operationCommand
                ));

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
                    "-USER_CREATE\n" +
                    "-EXIT\n");

            try {
                var commandString = scanner.nextLine();
                if (commandString.isEmpty()) {
                    System.out.println("Command cannot be empty");
                    continue;
                }
                var commandEnum = Command.valueOf(commandString);
                var operation = commandMap.get(commandEnum);
                operation.execute();
            } catch (ExitCommand e) {
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Unknown command");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }
    }
}
