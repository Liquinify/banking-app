package com.example;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

public class Auth {
    private final HashMap<String, User> users = new HashMap<>();
    private final UserSession userSession;

    public Auth(UserSession userSession) {
        this.userSession = userSession;
    }

    public boolean registerUser(String userName, String userPassword) {
        if (users.containsKey(userName)) {
            System.err.println("Username with this name already exists.");
            return false;
        }
        String password = hashPassword(userPassword);
        User newUser = new User(userName, password, 1000, UserRoles.CUSTOMER);
        users.put(userName, newUser);
        userSession.getNewSession(newUser);
        return true;
    }

    public boolean loginUser(String login, String password) {
        User userLogin = users.get(login);
        if (userLogin == null) {
            System.err.println("Username does not exist.");
            return false;
        }

        String hashedPassword = hashPassword(password);
        if (!hashedPassword.equals(userLogin.password())) {
            System.err.println("Incorrect password.");
            return false;
        }

        userSession.getNewSession(userLogin);
        return true;
    }

    private static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] passwordBytes = password.getBytes();
            md.update(passwordBytes);
            byte[] bytes = md.digest();
            String hashedPassword = hexToBytes(bytes);

            return hashedPassword;
        } catch (NoSuchAlgorithmException e) {
            System.err.println("couldn't make digest of partial content " + e);
        }

        return "";
    }

    private static String hexToBytes(byte[] bytes) {
        StringBuilder hexPassword = new StringBuilder();
        for (byte hexByte : bytes) {
            hexPassword.append(String.format("%02X", hexByte));
        }

        return hexPassword.toString();
    }
}
