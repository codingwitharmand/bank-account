package com.cwa.bankaccount.account.api;

import java.math.BigDecimal;

import com.cwa.bankaccount.account.domain.AccountStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record UpdateAccountRequest(

        @NotBlank
        String ownerName,

        @NotNull
        @PositiveOrZero
        BigDecimal balance,

        @NotNull
        AccountStatus status) {
}
