package com.example.banking.model;

import java.math.BigDecimal;

public record User(String username, String password, BigDecimal balance, UserRoles userRole) {}
