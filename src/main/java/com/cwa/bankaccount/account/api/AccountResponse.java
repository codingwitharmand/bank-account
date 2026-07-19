package com.cwa.bankaccount.account.api;

import java.math.BigDecimal;
import java.time.Instant;

import com.cwa.bankaccount.account.domain.AccountStatus;
import com.cwa.bankaccount.account.domain.AccountType;
import com.cwa.bankaccount.account.domain.Currency;

public record AccountResponse(
        String id,
        String accountNumber,
        String ownerName,
        BigDecimal balance,
        Currency currency,
        AccountType accountType,
        AccountStatus status,
        Instant createdAt,
        Instant updatedAt) {
}
