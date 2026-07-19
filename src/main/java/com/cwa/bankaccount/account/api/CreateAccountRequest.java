package com.cwa.bankaccount.account.api;

import java.math.BigDecimal;

import com.cwa.bankaccount.account.domain.AccountType;
import com.cwa.bankaccount.account.domain.Currency;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateAccountRequest(

        @NotBlank
        @Pattern(regexp = "^[A-Z0-9]{8,34}$", message = "accountNumber must be 8-34 uppercase alphanumeric characters")
        String accountNumber,

        @NotBlank
        String ownerName,

        @NotNull
        @PositiveOrZero
        BigDecimal balance,

        @NotNull
        Currency currency,

        @NotNull
        AccountType accountType) {
}
