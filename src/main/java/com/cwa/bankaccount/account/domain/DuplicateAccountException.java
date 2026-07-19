package com.cwa.bankaccount.account.domain;

public class DuplicateAccountException extends RuntimeException {

    public DuplicateAccountException(String id) {
        super("Bank account already exists: " + id);
    }
}
