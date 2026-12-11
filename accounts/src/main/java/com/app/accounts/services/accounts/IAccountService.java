package com.app.accounts.services.accounts;

import com.app.accounts.dtos.accounts.AccountRequestDto;
import com.app.accounts.dtos.accounts.AccountResponseDto;

import java.util.List;

public interface IAccountService {
    List<AccountResponseDto> findAllAccounts();
    AccountResponseDto findAccountById(Long id);
    void createAccount(AccountRequestDto accountRequestDto);
    AccountResponseDto updateAccountById(Long id, AccountRequestDto accountRequestDto);
    void deleteAccount(Long id);
}
