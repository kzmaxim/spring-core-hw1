package com.tkachev.errors;

public class AccountNotFoundException extends RuntimeException {
    private static final String message = "Account not found";
    public AccountNotFoundException() {
        super(message);
    }
}
