package com.example.spring.core.project.user;

import com.example.spring.core.project.account.AccountService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private final Map<Integer, User> userMap;
    private int idCounter;
    private final AccountService accountService;

    public UserService(AccountService accountService) {
        this.accountService = accountService;
        this.userMap = new HashMap<>();
        this.idCounter = 0;
    }

    public User createUser(String login) {
        idCounter++;
        var user = new User(idCounter, login, new ArrayList<>());
        var newAccount = accountService.createAccount(user);
        user.getAccountList().add(newAccount);
        userMap.put(idCounter, user);
       return user;
    }

    public User findById(int userId) {
        return userMap.get(userId);
    }

    public List<User> getAllUsers() {
        return userMap.values().stream().toList();
    }

    public void print() {
        System.out.println(userMap);
    }
}
