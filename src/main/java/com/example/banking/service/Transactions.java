package com.example.banking.service;

import com.example.banking.model.User;
import com.example.banking.repository.UserRepository;
import com.example.banking.session.UserSession;

public class Transactions {
    private final UserSession userSession;
    private final UserRepository users;

    public Transactions(UserRepository users, UserSession userSession) {
        this.users = users;
        this.userSession = userSession;
    }

    public boolean depositBalance(int depositedBalance) {
        User currentUser = userSession.getUserSession();

        if (depositedBalance <= 0) {
            System.out.println("Deposit amount must be positive.");
            return false;
        }

        User updatedUser = new User(
            currentUser.username(),
            currentUser.password(),
            currentUser.balance() + depositedBalance,
            currentUser.userRole()
        );
        users.updateUserData(currentUser.username(), updatedUser);
        userSession.getNewSession(updatedUser);

        return true;
    }

    public boolean withdrawBalance(int withdrawnBalance) {
        User currentUser = userSession.getUserSession();
        if (withdrawnBalance > currentUser.balance()) {
            System.out.println("Insufficient balance.");
            return false;
        }

        if (withdrawnBalance <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }

        User updatedUser = new User(
            currentUser.username(),
            currentUser.password(),
            currentUser.balance() - withdrawnBalance,
            currentUser.userRole()
        );
        users.updateUserData(currentUser.username(), updatedUser);
        userSession.getNewSession(updatedUser);

        return true;
    }

    public boolean transferBalance(int transferedBalance, String receivedUsername) {
        User currentUser = userSession.getUserSession();
        User receivedUser = users.getUser(receivedUsername);
        User updatedUser = new User(
            currentUser.username(),
            currentUser.password(),
            currentUser.balance() - transferedBalance,
            currentUser.userRole()
        );
        User updatedReceivedUser = new User(
            receivedUser.username(),
            receivedUser.password(),
            receivedUser.balance() + transferedBalance,
            receivedUser.userRole()
        );
        users.updateUserData(currentUser.username(), updatedUser);
        users.updateUserData(receivedUsername, updatedReceivedUser);
        userSession.getNewSession(updatedUser);

        return true;
    }
}
