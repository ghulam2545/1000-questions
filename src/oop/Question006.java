package oop;

/*
Write a Java program to create a class called Account with instance variables accountNumber and balance. Implement a parameterized constructor that initializes these variables with validation:
accountNumber should be non-null and non-empty.
balance should be non-negative.
Print an error message if the validation fails.
*/

import java.math.BigDecimal;
import java.util.Objects;

public class Question006 {
    public static void main(String[] args) {
//        Account a0 = new Account(null, null);
//        System.out.println(a0);

//        Account a1 = new Account("", BigDecimal.valueOf(-34));
//        System.out.println(a1);

//        Account a2 = new Account("112233", BigDecimal.valueOf(-2000000));
//        System.out.println(a2);

        Account a3 = new Account("112233", BigDecimal.valueOf(2000000));
        System.out.println(a3);
    }
}

final class Account {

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