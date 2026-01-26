package com.example.spring.core.project.listener;

import com.example.spring.core.project.account.AccountService;
import com.example.spring.core.project.user.User;
import com.example.spring.core.project.user.UserService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Scanner;

@Component
public class AccountTransferCommand implements OperationCommand {
    private final Scanner scanner;
    private final AccountService accountService;
    private final UserService userService;

    public AccountTransferCommand(Scanner scanner, AccountService accountService, UserService userService) {
        this.scanner = scanner;
        this.accountService = accountService;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter source account ID:");
        int sourceId = Integer.parseInt(scanner.nextLine());
        var sourceUser = checkAccount(sourceId);
        System.out.println("Enter target account ID:");
        int targetId = Integer.parseInt(scanner.nextLine());
        var targetUser = checkAccount(targetId);
        System.out.println("Enter amount to transfer:");
        int amount = Integer.parseInt(scanner.nextLine());
        var commissionRate = new BigDecimal(1);
        if (sourceUser != targetUser) {
            commissionRate = new BigDecimal(0.5);
        }
        accountService.transfer(sourceId, targetId, amount, commissionRate);
        System.out.printf("Amount %d transferred from account ID %d to account ID %d", amount, sourceId, targetId);


    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_TRANSFER;
    }

    public User checkAccount(int id) {
        var users = userService.getAllUsers();
        User user1 = null;
        for (User user : users
        ) {
            var accounts = user.getAccountList();
            var check = accounts.stream().anyMatch(u -> u.getId() == id);
            if (check) {
                user1 = user;
            } else {
                throw new IllegalArgumentException("Account with id: %d not found".formatted(id));
            }
        }
        return user1;
    }
}
