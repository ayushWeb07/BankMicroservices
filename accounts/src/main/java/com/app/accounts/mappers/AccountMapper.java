package com.app.accounts.mappers;

import com.app.accounts.dtos.accounts.AccountRequestDto;
import com.app.accounts.dtos.accounts.AccountResponseDto;
import com.app.accounts.dtos.customers.CustomerRequestDto;
import com.app.accounts.dtos.customers.CustomerResponseDto;
import com.app.accounts.entities.AccountEntity;
import com.app.accounts.entities.CustomerEntity;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {
    public AccountEntity toEntity(AccountRequestDto accountRequestDto) {
        AccountEntity accountEntity= new AccountEntity();
        accountEntity.setAccountType(accountRequestDto.accountType());
        accountEntity.setBranchAddress(accountRequestDto.branchAddress());
        accountEntity.setCustomerId(accountRequestDto.customerId());

        return accountEntity;
    }

    public AccountResponseDto toResponseDto(AccountEntity accountEntity) {
        return new AccountResponseDto(
                accountEntity.getId(),
                accountEntity.getAccountType(),
                accountEntity.getBranchAddress(),
                accountEntity.getCustomerId(),
                accountEntity.getCreatedAt(),
                accountEntity.getUpdatedAt());
    }
}
