package com.example.spring.core.project.exceptions;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(int id) {
        super("Account with id " + id + " not found");
    }
}
