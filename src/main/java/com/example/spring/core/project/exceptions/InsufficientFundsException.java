package com.example.spring.core.project.exceptions;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(int accountId, BigDecimal moneyAmount, int attemptedWithdraw) {
        super("Insufficient funds on account id=" +
                accountId + ", moneyAmount=" + moneyAmount +
                ", attempted withdraw=" + attemptedWithdraw
        );
    }
}
