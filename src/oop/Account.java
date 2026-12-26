package oop;

import java.math.BigDecimal;
import java.util.Objects;

public final class Account {

    private final String accountNumber;
    private final BigDecimal balance;

    public Account(String accountNumber, BigDecimal balance) {
        Objects.requireNonNull(accountNumber, "Account number must not be null");
        if (accountNumber.isBlank()) throw new IllegalArgumentException("Account number must not be blank");

        Objects.requireNonNull(balance, "Balance must not be null");
        if (balance.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Balance must not be negative");

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    @Override
    public String toString() {
        return String.format("[AccountNumber: %s, Balance: %s]", accountNumber, balance);
    }
}
