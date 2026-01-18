package com.bank.account.error;

public class ConflictException extends RuntimeException {
    public ConflictException(String msg) { super(msg); }
}
