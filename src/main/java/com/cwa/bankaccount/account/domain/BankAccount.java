package com.cwa.bankaccount.account.domain;

import java.math.BigDecimal;
import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "bank_account")
public class BankAccount {

    @Id
    private String id;

    private String accountNumber;

    private String ownerName;

    private BigDecimal balance;

    private Currency currency;

    private AccountType accountType;

    private AccountStatus status;

    private Instant createdAt;

    private Instant updatedAt;

    @Version
    private Long version;
}
