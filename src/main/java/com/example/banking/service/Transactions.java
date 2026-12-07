package com.example.banking.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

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

    public boolean depositBalance(BigDecimal depositedBalance) {
        User currentUser = userSession.getUserSession();

        if (depositedBalance.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Deposit amount must be positive and bigger than 0.");
            return false;
        }

        User updatedUser = new User(
            currentUser.username(),
            currentUser.password(),
            currentUser.balance().add(depositedBalance).setScale(2, RoundingMode.HALF_EVEN),
            currentUser.userRole()
        );
        users.updateUserData(currentUser.username(), updatedUser);
        userSession.getNewSession(updatedUser);

        return true;
    }

    public boolean withdrawBalance(BigDecimal withdrawnBalance) {
        User currentUser = userSession.getUserSession();
        if (currentUser.balance().compareTo(withdrawnBalance) < 0) {
            System.out.println("Insufficient balance.");
            return false;
        }

        if (withdrawnBalance.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Withdrawal amount must be positive and bigger than 0.");
            return false;
        }

        User updatedUser = new User(
            currentUser.username(),
            currentUser.password(),
            currentUser.balance().subtract(withdrawnBalance).setScale(2, RoundingMode.HALF_EVEN),
            currentUser.userRole()
        );
        users.updateUserData(currentUser.username(), updatedUser);
        userSession.getNewSession(updatedUser);

        return true;
    }

    public boolean transferBalance(BigDecimal transferedBalance, String receivedUsername) {
        User currentUser = userSession.getUserSession();
        User receivedUser = users.getUser(receivedUsername);
        User updatedUser = new User(
            currentUser.username(),
            currentUser.password(),
            currentUser.balance().subtract(transferedBalance).setScale(2, RoundingMode.HALF_EVEN),
            currentUser.userRole()
        );
        User updatedReceivedUser = new User(
            receivedUser.username(),
            receivedUser.password(),
            receivedUser.balance().add(transferedBalance).setScale(2, RoundingMode.HALF_EVEN),
            receivedUser.userRole()
        );
        users.updateUserData(currentUser.username(), updatedUser);
        users.updateUserData(receivedUsername, updatedReceivedUser);
        userSession.getNewSession(updatedUser);

        return true;
    }
}
