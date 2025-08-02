package com.tkachev.errors;

public class AmountException extends RuntimeException {
    private static final String message = "Not enough amount: ";
    public AmountException(double difference) {
        super(message + difference);
    }
    public AmountException(String message) {
        super(message);
    }
}
