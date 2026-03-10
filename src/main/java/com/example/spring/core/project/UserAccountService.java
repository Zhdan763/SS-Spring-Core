package com.example.spring.core.project;

import com.example.spring.core.project.account.Account;
import com.example.spring.core.project.account.AccountService;
import com.example.spring.core.project.exceptions.AccountCloseException;
import com.example.spring.core.project.user.User;
import com.example.spring.core.project.user.UserService;
import org.springframework.stereotype.Component;

@Component
public class UserAccountService {
    private final UserService userService;
    private final AccountService accountService;

    public UserAccountService(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public Account accountCreate(int userId) {
        var user = userService.findById(userId);
        var account = accountService.createAccount(userId);
        user.getAccountList().add(account);
        return account;
    }

    public User userCreate(String login) {
        var user = userService.createUser(login);
        var account = accountService.createAccount(user.getId());
        user.getAccountList().add(account);
        return user;
    }

    public void accountClose(int accountId) {
        var account = accountService.findAccountById(accountId);
        var user = userService.findById(account.getUserId());
        var accounts = user.getAccountList();
        var accountsSize = accounts.size();
        if (accountsSize == 1) {
            throw new AccountCloseException(accountId);
        }
        var deposit = account.getDeposit();
        accountService.closeAccount(accountId);
        accounts.remove(account);
        var firstAccount = accounts.get(0);
        var depositFirstAcc = firstAccount.getDeposit();
        var depositFinal = depositFirstAcc.add(deposit);
        accounts.get(0).setDeposit(depositFinal);
    }
}
