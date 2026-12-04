package com.example.banking.model;

public record User(String username, String password, int balance, UserRoles userRole) {}
