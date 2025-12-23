package com.example.paymentApp.exception;

public class PaymentAlreadyCancelledException extends RuntimeException {
    public PaymentAlreadyCancelledException(String message) {
        super(message);
    }
}

