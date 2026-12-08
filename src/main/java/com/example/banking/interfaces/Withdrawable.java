package com.example.banking.interfaces;

import java.math.BigDecimal;

public interface Withdrawable {
    void withdraw(BigDecimal amount);

    default boolean isPositive(BigDecimal amount) {
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }
}