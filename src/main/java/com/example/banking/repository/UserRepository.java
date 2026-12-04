package com.example.banking.repository;

import java.util.HashMap;
import java.util.Map;

import com.example.banking.model.User;

public class UserRepository {
    private final Map<String, User> userList = new HashMap<>();

    public boolean containsUser(String username) {
        return userList.containsKey(username);
    }

    public User getUser(String username) {
        return userList.get(username);
    }

    public void updateUserData(String username, User userData) {
        userList.replace(username, userData);
    }

    public void addNewUser(String username, User userData) {
        userList.put(username, userData);
    }
}
