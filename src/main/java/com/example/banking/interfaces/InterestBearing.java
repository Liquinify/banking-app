package com.example.banking.interfaces;

import java.math.BigDecimal;
import java.math.RoundingMode;

public interface InterestBearing {
    BigDecimal balance();
    BigDecimal interestRate();

    default BigDecimal calculateInterest() {
        return balance()
                .multiply(interestRate())
                .setScale(2, RoundingMode.HALF_EVEN);
    }
}