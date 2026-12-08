package com.example.banking.model.Users;

import com.example.banking.model.Accounts.Account;

public record User(String username, String password, Account account, UserRoles userRole) {}
