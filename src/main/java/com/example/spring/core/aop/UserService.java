package com.example.spring.core.aop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class UserService {
    private Long userId;
    private String name;

    public UserService(
            @Value("123") Long userId,
            @Value("andrey") String name) {
        this.userId = userId;
        this.name = name;
        System.out.println("before: " + userId + name);
    }

    @NotNullArgs
    public void updateName(Long userId2, String name1) {
        userId = userId2;
        name = name1;
        System.out.println("after: " + userId + name);
    }
}
