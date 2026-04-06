package com.example.spring.core.project.account;

import com.example.spring.core.project.exceptions.AccountNotFoundException;
import com.example.spring.core.project.exceptions.IncorrectAmountException;
import com.example.spring.core.project.exceptions.InsufficientFundsException;
import com.example.spring.core.project.exceptions.TransferException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class AccountService {

    private final Map<Integer, Account> accountMap;
    private int idCounter;
    private final AccountProperties accountProperties;


    public AccountService(AccountProperties accountProperties) {
        this.accountProperties = accountProperties;
        this.accountMap = new HashMap<>();
        this.idCounter = 0;
    }

    public Account createAccount(int userId) {
        idCounter++;
        var account = new Account(idCounter, userId, accountProperties.getDefaultAmount());
        accountMap.put(idCounter, account);
        return account;
    }

    public void deposit(int accountId, int deposit) {
        if (deposit < 0) {
            throw new IncorrectAmountException(deposit);
        }
        var account = accountMap.get(accountId);
        var depositId = account.getDeposit();
        var totalDeposit = depositId.add(BigDecimal.valueOf(deposit));
        account.setDeposit(totalDeposit);

    }

    public void withdraw(int accountId, int deposit) {
        if (deposit < 0) {
            throw new IncorrectAmountException(deposit);
        }
        var account = accountMap.get(accountId);
        var depositId = account.getDeposit();
        var check = depositId.subtract(BigDecimal.valueOf(deposit));
        if (check.compareTo(BigDecimal.ZERO) < 0) {
            throw new InsufficientFundsException(accountId, depositId, deposit);
        }
        var totalDeposit = depositId.subtract(BigDecimal.valueOf(deposit));
        account.setDeposit(totalDeposit);
    }

    public void transfer(int sourceId, int targetId, int amount) {
        if (amount < 0) {
            throw new IncorrectAmountException(amount);
        }
        var sourceAccount = accountMap.get(sourceId);
        var targetAccount = accountMap.get(targetId);
        var sourceDeposit = sourceAccount.getDeposit();
        var targetDeposit = targetAccount.getDeposit();
        var amountBigDecimal = new BigDecimal(amount);
        var commission = new BigDecimal(0);
        var transfer = amountBigDecimal;
        if (sourceAccount.getUserId() != targetAccount.getUserId()) {
            commission = (amountBigDecimal.multiply(accountProperties.getCommissionRate()));
            transfer = new BigDecimal(amount).subtract(commission);
        }
        var check = sourceDeposit.subtract(amountBigDecimal);
        if (check.compareTo(BigDecimal.ZERO) < 0) {
            throw new TransferException(sourceId, targetId, sourceDeposit, amount, commission);
        }
        sourceAccount.setDeposit(sourceDeposit.subtract(amountBigDecimal));
        targetAccount.setDeposit(targetDeposit.add(transfer));
    }

    public void closeAccount(int accountId) {
        accountMap.remove(accountId);
    }

    public Account findAccountById(int accountId) {
        Account account = accountMap.get(accountId);
        if (account == null) {
            throw new AccountNotFoundException(accountId);
        }
        return account;
    }
}
