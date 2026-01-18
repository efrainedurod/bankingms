package com.bank.customer.error;

public class ConflictException extends RuntimeException {
    public ConflictException(String msg) { super(msg); }
}
