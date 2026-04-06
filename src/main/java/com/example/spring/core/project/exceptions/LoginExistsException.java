package com.example.spring.core.project.exceptions;

public class LoginExistsException extends RuntimeException {
    public LoginExistsException(String login) {
        super("User with login: " + login + " already exists");
    }
}

