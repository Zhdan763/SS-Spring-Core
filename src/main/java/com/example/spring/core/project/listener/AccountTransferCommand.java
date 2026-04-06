package com.example.spring.core.project.listener;

import com.example.spring.core.project.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountTransferCommand implements OperationCommand {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountTransferCommand(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter source account ID:");
        int sourceId = Integer.parseInt(scanner.nextLine());
        accountService.findAccountById(sourceId);
        System.out.println("Enter target account ID:");
        int targetId = Integer.parseInt(scanner.nextLine());
        accountService.findAccountById(targetId);
        System.out.println("Enter amount to transfer:");
        int amount = Integer.parseInt(scanner.nextLine());
        accountService.transfer(sourceId, targetId, amount);
        System.out.printf("Amount %d transferred from account ID %d to account ID %d", amount, sourceId, targetId);
    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_TRANSFER;
    }

}
