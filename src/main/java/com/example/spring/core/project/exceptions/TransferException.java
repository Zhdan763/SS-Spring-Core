package com.example.spring.core.project.exceptions;

import java.math.BigDecimal;

public class TransferException extends RuntimeException {
    public TransferException(
            int sourceId,
            int targetId,
            BigDecimal sourceDeposit,
            int amount,
            BigDecimal commission) {
        super("Transfer from account " + sourceId +
                " to " + targetId +
                " is not possible because insufficient funds. Source deposit: " + sourceDeposit +
                ", amount: " + amount + ", commission: " + commission);
    }
}
