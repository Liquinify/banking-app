package com.example.banking.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.example.banking.exceptions.InsufficientFundsException;
import com.example.banking.exceptions.InvalidAmountException;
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

    public void depositBalance(BigDecimal depositedBalance) {
        User currentUser = userSession.getUserSession();

        if (depositedBalance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero.");
        }

        User updatedUser = new User(
            currentUser.username(),
            currentUser.password(),
            currentUser.balance().add(depositedBalance).setScale(2, RoundingMode.HALF_EVEN),
            currentUser.userRole()
        );
        users.updateUserData(currentUser.username(), updatedUser);
        userSession.getNewSession(updatedUser);
    }

    public void withdrawBalance(BigDecimal withdrawnBalance) {
        User currentUser = userSession.getUserSession();
        if (currentUser.balance().compareTo(withdrawnBalance) < 0) {
            throw new InsufficientFundsException("Insufficient balance.");
        }

        if (withdrawnBalance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        }

        User updatedUser = new User(
            currentUser.username(),
            currentUser.password(),
            currentUser.balance().subtract(withdrawnBalance).setScale(2, RoundingMode.HALF_EVEN),
            currentUser.userRole()
        );
        users.updateUserData(currentUser.username(), updatedUser);
        userSession.getNewSession(updatedUser);
    }

    public void transferBalance(BigDecimal transferedBalance, String receivedUsername) {
        User currentUser = userSession.getUserSession();
        User receivedUser = users.getUser(receivedUsername);

        if (currentUser.balance().compareTo(transferedBalance) < 0) {
            throw new InsufficientFundsException("Insufficient balance.");
        }

        if (transferedBalance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero.");
        }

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
    }
}
