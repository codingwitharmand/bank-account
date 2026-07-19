package com.cwa.bankaccount.account.domain;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(String id, BigDecimal balance, BigDecimal amount) {
        super("Account " + id + " has insufficient funds: balance=" + balance + ", requested=" + amount);
    }
}
