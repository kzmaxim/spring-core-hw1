package com.tkachev.errors;

public class AccountAlreadyExistsException extends RuntimeException {
    private static final String message = "Account already exists";
    public AccountAlreadyExistsException() {
        super(message);
    }
}
