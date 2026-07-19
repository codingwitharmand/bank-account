package com.cwa.bankaccount.account.application;

import java.time.Instant;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.cwa.bankaccount.account.api.AccountResponse;
import com.cwa.bankaccount.account.api.CreateAccountRequest;
import com.cwa.bankaccount.account.api.UpdateAccountRequest;
import com.cwa.bankaccount.account.domain.AccountNotFoundException;
import com.cwa.bankaccount.account.domain.AccountStatus;
import com.cwa.bankaccount.account.domain.AccountType;
import com.cwa.bankaccount.account.domain.BankAccount;
import com.cwa.bankaccount.account.domain.DuplicateAccountException;
import com.cwa.bankaccount.account.infrastructure.BankAccountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
class BankAccountServiceImpl implements BankAccountService {

    private final BankAccountRepository repository;
    private final BankAccountMapper mapper;

    @Override
    public AccountResponse create(CreateAccountRequest request) {
        repository.findByAccountNumber(request.accountNumber()).ifPresent(existing -> {
            throw new DuplicateAccountException(request.accountNumber());
        });

        BankAccount account = mapper.toEntity(request);
        Instant now = Instant.now();
        account.setStatus(AccountStatus.ACTIVE);
        account.setCreatedAt(now);
        account.setUpdatedAt(now);

        return mapper.toResponse(repository.save(account));
    }

    @Override
    public AccountResponse getById(String id) {
        return mapper.toResponse(findAccountOrThrow(id));
    }

    @Override
    public Page<AccountResponse> list(Pageable pageable, AccountStatus status, AccountType accountType) {
        Page<BankAccount> page;
        if (status != null && accountType != null) {
            page = repository.findByStatusAndAccountType(status, accountType, pageable);
        } else if (status != null) {
            page = repository.findByStatus(status, pageable);
        } else if (accountType != null) {
            page = repository.findByAccountType(accountType, pageable);
        } else {
            page = repository.findAll(pageable);
        }
        return page.map(mapper::toResponse);
    }

    @Override
    public AccountResponse update(String id, UpdateAccountRequest request) {
        BankAccount account = findAccountOrThrow(id);
        mapper.updateEntityFromRequest(request, account);
        account.setUpdatedAt(Instant.now());
        return mapper.toResponse(repository.save(account));
    }

    @Override
    public AccountResponse patch(String id, AccountStatus status) {
        BankAccount account = findAccountOrThrow(id);
        account.setStatus(status);
        account.setUpdatedAt(Instant.now());
        return mapper.toResponse(repository.save(account));
    }

    @Override
    public void softDelete(String id) {
        BankAccount account = findAccountOrThrow(id);
        account.setStatus(AccountStatus.CLOSED);
        account.setUpdatedAt(Instant.now());
        repository.save(account);
    }

    private BankAccount findAccountOrThrow(String id) {
        return repository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
    }
}
