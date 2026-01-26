package com.example.spring.core.project.listener;

import com.example.spring.core.project.account.Account;
import com.example.spring.core.project.account.AccountService;
import com.example.spring.core.project.user.User;
import com.example.spring.core.project.user.UserService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Scanner;

@Component
public class AccountCloseCommand implements OperationCommand {
    private final Scanner scanner;
    private final AccountService accountService;
    private final UserService userService;

    public AccountCloseCommand(Scanner scanner, AccountService accountService, UserService userService) {
        this.scanner = scanner;
        this.accountService = accountService;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account id to close:\n");
        int accountId = Integer.parseInt(scanner.nextLine());
        var user = checkAccount(accountId);
        closeAccount(user, accountId);
        System.out.printf("Account with id=%s has been close.", accountId);
    }

    @Override
    public Command getCommand() {
        return Command.ACCOUNT_CLOSE;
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

    public void closeAccount(User user, int accountId) {
        var accounts = user.getAccountList();
        var accountsSize = accounts.size();
        if (accountsSize == 1) {
            throw new IllegalArgumentException(
                    "You can't close account with id: %d because there's only one account.".formatted(accountId)
            );
        }
        var deposit = new BigDecimal(0);
        for (Account account : accounts
        ) {
            if (account.getId() == accountId) {
                deposit = account.getDeposit();
            }
        }
        accountService.closeAccount(accountId);
        user.getAccountList().removeIf(a -> a.getId() == accountId);
        var accountsNew = user.getAccountList();
        var targetDeposit = accountsNew.get(0).getDeposit();
        var targetDepositFinal = targetDeposit.add(deposit);
        accounts.get(0).setDeposit(targetDepositFinal);

    }
}

