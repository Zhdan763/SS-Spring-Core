package com.example.spring.core.project.listener;

import com.example.spring.core.project.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountWithdrawCommand implements OperationCommand {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountWithdrawCommand(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account ID to withdraw from:\n");
        int accountId = Integer.parseInt(scanner.nextLine());
        accountService.findAccountById(accountId);
        System.out.println("Enter amount to withdraw:\n");
        int deposit = Integer.parseInt(scanner.nextLine());
        accountService.withdraw(accountId, deposit);
        System.out.printf("Amount %d withdraw from account ID: %d\n", deposit, accountId);
    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_WITHDRAW;
    }

}
