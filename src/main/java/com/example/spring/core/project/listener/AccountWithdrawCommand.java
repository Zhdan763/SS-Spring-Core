package com.example.spring.core.project.listener;

import com.example.spring.core.project.account.AccountService;
import com.example.spring.core.project.user.User;
import com.example.spring.core.project.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountWithdrawCommand implements OperationCommand {
    private final Scanner scanner;
    private final AccountService accountService;
    private final UserService userService;

    public AccountWithdrawCommand(Scanner scanner, AccountService accountService, UserService userService) {
        this.scanner = scanner;
        this.accountService = accountService;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account ID to withdraw from:\n");
        int accountId = Integer.parseInt(scanner.nextLine());
        checkAccount(accountId);
        System.out.println("Enter amount to withdraw:\n");
        int deposit = Integer.parseInt(scanner.nextLine());
        accountService.withdraw(accountId, deposit);
        System.out.printf("Amount %d withdraw from account ID: %d\n", deposit, accountId);
    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_WITHDRAW;
    }

    public void checkAccount(int id) {
        var users = userService.getAllUsers();
        for (User user : users
        ) {
            var accounts = user.getAccountList();
            var check = accounts.stream().anyMatch(u -> u.getId() == id);
            if (!check) {
                throw new IllegalArgumentException("Account with id: %d not found".formatted(id));
            }
        }
    }
}
