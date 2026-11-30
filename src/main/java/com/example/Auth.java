package com.example;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

public class Auth {
    private static final HashMap<String, User> users = new HashMap<>();

    public static void registerUser(String userName, String userPassword) {
        if (users.containsKey(userName)) {
            System.err.println("Username with this name already exists.");
        }
        String password = hashPassword(userPassword);
        User newUser = new User(userName, password, 1000, UserRoles.CUSTOMER);
        users.put(userName, newUser);
        System.out.println(users);
    }

    public static void loginUser(String login, String password) {
        User user = users.get(login);
        if (user == null) {
            System.err.println("Username does not exist.");
            return;
        }

        String hashedPassword = hashPassword(password);
        if (!hashedPassword.equals(user.password())) {
            System.err.println("Incorrect password.");
            return;
        }

        System.out.println("Login successful.");
    }

    private static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] passwordBytes = password.getBytes();
            md.update(passwordBytes);
            byte[] bytes = md.digest();
            String hashedPassword = hexToBytes(bytes);

            return hashedPassword;
        } catch (NoSuchAlgorithmException de) {
            System.err.println("couldn't make digest of partial content " + de);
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
