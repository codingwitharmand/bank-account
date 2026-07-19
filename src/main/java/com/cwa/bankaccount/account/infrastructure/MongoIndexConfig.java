package com.cwa.bankaccount.account.infrastructure;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.data.mongodb.core.index.IndexOperations;

import com.cwa.bankaccount.account.domain.BankAccount;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
class MongoIndexConfig {

    private final MongoTemplate mongoTemplate;

    @PostConstruct
    void ensureIndexes() {
        IndexOperations indexOps = mongoTemplate.indexOps(BankAccount.class);
        indexOps.createIndex(new Index().on("accountNumber", Sort.Direction.ASC).unique());
    }
}
