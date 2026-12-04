package com.example.banking.session;

import com.example.banking.model.User;

public class UserSession {
    private User userSession;

    public void getNewSession(User user) {
        this.userSession = user;
    }

    public void logoutUserSession() {
        this.userSession = null;
    }

    public User getUserSession() {
        return userSession;
    }
}
