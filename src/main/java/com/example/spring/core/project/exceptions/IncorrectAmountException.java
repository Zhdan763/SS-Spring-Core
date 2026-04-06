package com.example.spring.core.project.exceptions;

public class IncorrectAmountException extends RuntimeException {
    public IncorrectAmountException(int amount) {
        super("The amount cannot be negative: %d".formatted(amount));
    }
}
