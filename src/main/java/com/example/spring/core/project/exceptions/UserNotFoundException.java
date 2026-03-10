package com.example.spring.core.project.exceptions;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(int id) {
        super("User with id " + id + " not found");
    }
}
