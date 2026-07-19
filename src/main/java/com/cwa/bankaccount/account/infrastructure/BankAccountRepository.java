package com.cwa.bankaccount.account.infrastructure;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.cwa.bankaccount.account.domain.AccountStatus;
import com.cwa.bankaccount.account.domain.AccountType;
import com.cwa.bankaccount.account.domain.BankAccount;

public interface BankAccountRepository extends MongoRepository<BankAccount, String> {

    Optional<BankAccount> findByAccountNumber(String accountNumber);

    List<BankAccount> findByStatus(AccountStatus status);

    Page<BankAccount> findByStatus(AccountStatus status, Pageable pageable);

    Page<BankAccount> findByAccountType(AccountType accountType, Pageable pageable);

    Page<BankAccount> findByStatusAndAccountType(AccountStatus status, AccountType accountType, Pageable pageable);
}
