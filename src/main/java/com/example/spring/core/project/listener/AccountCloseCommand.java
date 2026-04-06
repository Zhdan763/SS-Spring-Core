package com.example.spring.core.project.listener;

import com.example.spring.core.project.UserAccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountCloseCommand implements OperationCommand {
    private final Scanner scanner;
    private final UserAccountService userAccountService;

    public AccountCloseCommand(Scanner scanner, UserAccountService userAccountService) {
        this.scanner = scanner;
        this.userAccountService = userAccountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account id to close:\n");
        int accountId = Integer.parseInt(scanner.nextLine());
        userAccountService.accountClose(accountId);
        System.out.printf("Account with id=%s has been close.", accountId);
    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_CLOSE;
    }


}

