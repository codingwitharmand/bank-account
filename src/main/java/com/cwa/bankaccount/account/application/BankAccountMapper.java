package com.cwa.bankaccount.account.application;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.cwa.bankaccount.account.api.AccountResponse;
import com.cwa.bankaccount.account.api.CreateAccountRequest;
import com.cwa.bankaccount.account.api.UpdateAccountRequest;
import com.cwa.bankaccount.account.domain.BankAccount;

@Mapper(componentModel = "spring")
interface BankAccountMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    BankAccount toEntity(CreateAccountRequest request);

    AccountResponse toResponse(BankAccount account);

    List<AccountResponse> toResponseList(List<BankAccount> accounts);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "accountNumber", ignore = true)
    @Mapping(target = "currency", ignore = true)
    @Mapping(target = "accountType", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateEntityFromRequest(UpdateAccountRequest request, @MappingTarget BankAccount account);
}
