package com.bank.account.error;

public class BalanceNotAvailableException extends RuntimeException {
    public BalanceNotAvailableException() { super("Saldo no disponible"); }
}
