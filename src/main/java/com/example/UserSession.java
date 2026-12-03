package com.example;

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
