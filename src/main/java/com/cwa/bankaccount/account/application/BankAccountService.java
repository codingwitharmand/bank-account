package com.cwa.bankaccount.account.application;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.cwa.bankaccount.account.api.AccountResponse;
import com.cwa.bankaccount.account.api.CreateAccountRequest;
import com.cwa.bankaccount.account.api.UpdateAccountRequest;
import com.cwa.bankaccount.account.domain.AccountStatus;
import com.cwa.bankaccount.account.domain.AccountType;

public interface BankAccountService {

    AccountResponse create(CreateAccountRequest request);

    AccountResponse getById(String id);

    Page<AccountResponse> list(Pageable pageable, AccountStatus status, AccountType accountType);

    AccountResponse update(String id, UpdateAccountRequest request);

    AccountResponse patch(String id, AccountStatus status);

    void softDelete(String id);
}
