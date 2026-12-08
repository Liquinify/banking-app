package com.example.banking.repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.example.banking.model.Users.User;

public class UserRepository {
    private final Map<String, User> userList = new LinkedHashMap<>();

    public boolean containsUser(String username) {
        return userList.containsKey(username);
    }

    public User getUser(String username) {
        return userList.get(username);
    }

    public List<String> getUsernames() {
        return List.copyOf(userList.keySet());
    }

    public void updateUserData(String username, User userData) {
        userList.replace(username, userData);
    }

    public void addNewUser(String username, User userData) {
        userList.put(username, userData);
    }
}
