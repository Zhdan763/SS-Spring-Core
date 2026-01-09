package com.example.spring.core.ioc.applicationcontext;

public class UserMessageService {

    public String createMessage(String name) {
        String message = String.format("Привет, %s, добро пожаловать!", name);
        return message;
    }


}
