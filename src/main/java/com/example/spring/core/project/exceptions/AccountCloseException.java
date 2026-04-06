package com.example.spring.core.project.exceptions;

public class AccountCloseException extends RuntimeException {
    public AccountCloseException(int accountId) {
        super("You can't close account with id: %d because there's only one account.".formatted(accountId));
    }
}
