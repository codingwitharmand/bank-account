package com.cwa.bankaccount.account.api;

import com.cwa.bankaccount.account.domain.AccountStatus;

import jakarta.validation.constraints.NotNull;

public record PatchAccountStatusRequest(

        @NotNull
        AccountStatus status) {
}
