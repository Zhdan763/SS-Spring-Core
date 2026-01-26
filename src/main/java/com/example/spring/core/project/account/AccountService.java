package com.example.spring.core.project.account;

import com.example.spring.core.project.user.User;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;


public class AccountService {

    private final Map<Integer, Account> accountMap;
    private int idCounter;


    public AccountService() {
        this.accountMap = new HashMap<>();
        this.idCounter = 0;
    }

    public Account createAccount(User user) {
        idCounter++;
        var account = new Account(idCounter, user.getId(), new BigDecimal(10));
        accountMap.put(idCounter, account);
        return account;
    }

    public void deposit(int accountId, int deposit) {
        var account = accountMap.get(accountId);
        var depositId = account.getDeposit();
        var totalDeposit = depositId.add(BigDecimal.valueOf(deposit));
        account.setDeposit(totalDeposit);

    }

    public void withdraw(int accountId, int deposit) {
        var account = accountMap.get(accountId);
        var depositId = account.getDeposit();
        var totalDeposit = depositId.subtract(BigDecimal.valueOf(deposit));
        account.setDeposit(totalDeposit);
    }

    public void transfer(int sourceId, int targetId, int amount, BigDecimal commissionRate) {
        var sourceAccount = accountMap.get(sourceId);
        var sourceDeposit = sourceAccount.getDeposit();
        BigDecimal commission = (BigDecimal.valueOf(amount)).multiply(commissionRate);
        sourceAccount.setDeposit(sourceDeposit.subtract(commission));
        var targetAccount = accountMap.get(targetId);
        var targetDeposit = targetAccount.getDeposit();
        targetAccount.setDeposit(targetDeposit.add(BigDecimal.valueOf(amount)));
    }

    public void closeAccount(int accountId) {
        accountMap.remove(accountId);
    }
}
