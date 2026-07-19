package com.cwa.bankaccount.account.domain;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(String id) {
        super("Bank account not found: " + id);
    }
}
