package com.example.spring.core.project.user;

import com.example.spring.core.project.exceptions.LoginExistsException;
import com.example.spring.core.project.exceptions.UserNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private final Map<Integer, User> userMap;
    private int idCounter;

    public UserService() {
        this.userMap = new HashMap<>();
        this.idCounter = 0;
    }

    public User createUser(String login) {
        boolean exists = userMap.values().stream().anyMatch(u -> u.getLogin().equals(login));
        if (exists) {
            throw new LoginExistsException(login);
        }
        idCounter++;
        var user = new User(idCounter, login, new ArrayList<>());
        userMap.put(idCounter, user);
        return user;
    }

    public User findById(int userId) {
        User user = userMap.get(userId);
        if (user == null) {
            throw new UserNotFoundException(userId);
        }
        return userMap.get(userId);
    }

    public List<User> getAllUsers() {
        return userMap.values().stream().toList();
    }

}
