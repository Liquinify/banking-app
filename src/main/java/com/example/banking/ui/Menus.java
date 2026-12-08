package com.example.banking.ui;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Scanner;

import com.example.banking.auth.Auth;
import com.example.banking.exceptions.InsufficientFundsException;
import com.example.banking.exceptions.InvalidAmountException;
import com.example.banking.interfaces.InterestBearing;
import com.example.banking.model.Accounts.Account;
import com.example.banking.model.Accounts.CheckingAccount;
import com.example.banking.model.Accounts.SavingsAccount;
import com.example.banking.model.Users.User;
import com.example.banking.repository.UserRepository;
import com.example.banking.service.Transactions;
import com.example.banking.session.UserSession;

public class Menus {
    private final UserSession userSession;
    private final Auth auth;
    private final Transactions transactions;
    private final UserRepository userRepository;

    private static final Scanner appScanner = new Scanner(System.in);
    private boolean isAppRunning = true;

    public Menus(UserSession userSession, Auth auth, Transactions transactions, UserRepository userRepository) {
        this.userSession = userSession;
        this.auth = auth;
        this.transactions = transactions;
        this.userRepository = userRepository;
    }

    public void run() {
        while (isAppRunning) {
            mainMenu();
        }
    }

    public void mainMenu() {
        System.out.println("Banking app");
        System.out.println("-------------------");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");

        switch (readIntOption()) {
            case 1 -> registerUser();
            case 2 -> loginUser();
            case 3 -> isAppRunning = false;
            default -> System.out.println("Invalid option, pick 1-3");
        }
    }

    public void userMenu() {
        if (userSession.getUserSession() == null) {
            System.err.println("No user is currently logged in.");
            return;
        }

        while (userSession.getUserSession() != null) {
            User currentUser = userSession.getUserSession();
            System.out.println("--------------------------------");
            System.out.println("Welcome, " + currentUser.username());
            System.out.println("Current account balance: " + currentUser.account().balance());
            System.out.println("--------------------------------");
            System.out.println("1. Account Info");
            System.out.println("2. Deposit");
            System.out.println("3. Withdrawal");
            System.out.println("4. Transfer Money");
            System.out.println("5. Log out");

            switch (readIntOption()) {
                case 1 -> showAccountDetails(currentUser.account());
                case 2 -> handleDeposit();
                case 3 -> handleWithdrawal();
                case 4 -> handleTransfer();
                case 5 -> userSession.logoutUserSession();
                default -> System.out.println("Invalid option, pick 1-5");
            }
        }
    }

    private void registerUser() {
        System.out.println("Enter new username:");
        String username = appScanner.nextLine();
        System.out.println("Enter new password:");
        String password = appScanner.nextLine();

        Account account = createAccount();
        if (account != null && auth.registerUser(username, password, account)) {
            userMenu();
        }
    }

    private Account createAccount() {
        System.out.println("Choose account type:");
        System.out.println("1. Savings account");
        System.out.println("2. Checking account");

        return switch (readIntOption()) {
            case 1 -> new SavingsAccount(new BigDecimal("1000.00"), new BigDecimal("0.02"));
            case 2 -> new CheckingAccount(new BigDecimal("1000.00"), new BigDecimal("500.00"));
            default -> {
                System.out.println("Invalid account type.");
                yield null;
            }
        };
    }

    private void showAccountDetails(Account account) {
        System.out.println("Account type: " + account.getClass().getSimpleName());
        System.out.println("Balance: " + account.balance());
        if (account instanceof InterestBearing interestBearing) {
            System.out.println("Interest rate: " + interestBearing.interestRate());
            System.out.println("Estimated interest: " + interestBearing.calculateInterest());
        }
    }

    private void loginUser() {
        System.out.println("Enter username:");
        String username = appScanner.nextLine();
        System.out.println("Enter password:");
        String password = appScanner.nextLine();
        if (auth.loginUser(username, password)) {
            userMenu();
        }
    }

    private void handleTransfer() {
        List<String> usernames = userRepository.getUsernames().stream()
                .filter(username -> !username.equals(userSession.getUserSession().username()))
                .toList();
        if (usernames.isEmpty()) {
            System.out.println("There are no users to select.");
            return;
        }

        System.out.println("Select a user to make transfer to:");
        for (int i = 0; i < usernames.size(); i++) {
            System.out.println((i + 1) + ". " + usernames.get(i));
        }

        int selectedPosition = readIntOption();
        if (selectedPosition < 1 || selectedPosition > usernames.size()) {
            System.out.println("Invalid user selection.");
            return;
        }

        System.out.println("Enter the amount: ");
        String selectedUsername = usernames.get(selectedPosition - 1);

        try {
            transactions.transferBalance(readBigDecimalOption(), selectedUsername);
        } catch (InvalidAmountException | IllegalArgumentException | InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleDeposit() {
        System.out.println("Enter the amount to deposit:");
        try {
            transactions.depositBalance(readBigDecimalOption());
        } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleWithdrawal() {
        System.out.println("Enter the amount to withdraw:");
        try {
            transactions.withdrawBalance(readBigDecimalOption());
        } catch (InvalidAmountException | InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }

    private int readIntOption() {
        String input = appScanner.nextLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private BigDecimal readBigDecimalOption() {
        while (true) {
            String input = appScanner.nextLine();
            try {
                if (!input.matches("\\d+(\\.\\d{1,2})?")) {
                    System.out.println("Enter an amount with at most two decimal places.");
                    continue;
                }

                return new BigDecimal(input).setScale(2, RoundingMode.HALF_EVEN);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount, for example 12.50:");
            }
        }
    }
}
