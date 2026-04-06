package com.example.spring.core.project.listener;

import com.example.spring.core.project.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountDepositCommand implements OperationCommand {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountDepositCommand(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account id to deposit:\n");
        int accountId = Integer.parseInt(scanner.nextLine());
        accountService.findAccountById(accountId);
        System.out.println("Enter amount to deposit:\n");
        int deposit = Integer.parseInt(scanner.nextLine());
        accountService.deposit(accountId, deposit);
        System.out.printf("Amount %d deposited to account ID: %d\n", deposit, accountId);

    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_DEPOSIT;
    }


}
