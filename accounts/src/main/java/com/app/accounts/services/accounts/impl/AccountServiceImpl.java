package com.app.accounts.services.accounts.impl;

import com.app.accounts.dtos.accounts.AccountRequestDto;
import com.app.accounts.dtos.accounts.AccountResponseDto;
import com.app.accounts.entities.AccountEntity;
import com.app.accounts.entities.CustomerEntity;
import com.app.accounts.exceptions.ResourceAlreadyExistsException;
import com.app.accounts.exceptions.ResourceNotFoundException;
import com.app.accounts.mappers.AccountMapper;
import com.app.accounts.repositories.AccountRepository;
import com.app.accounts.repositories.CustomerRepository;
import com.app.accounts.services.accounts.IAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements IAccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper accountMapper;

    @Override
    public List<AccountResponseDto> findAllAccounts() {
        List<AccountEntity> accountEntities = this.accountRepository.findAll();

        return accountEntities
                .stream()
                .map(this.accountMapper::toResponseDto)
                .toList();
    }

    @Override
    public AccountResponseDto findAccountById(Long id) {
        AccountEntity accountEntity= this.accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Account not found with id: %d", id)));

        return this.accountMapper.toResponseDto(accountEntity);
    }

    @Override
    public void createAccount(AccountRequestDto accountRequestDto) {
        // check if customer even exists by such id
        this.customerRepository.findById(accountRequestDto.customerId())
                        .orElseThrow(() -> new ResourceNotFoundException(String.format("Customer not found with id: %d", accountRequestDto.customerId())));

        // check if account already exists for such customer id
        Optional<AccountEntity> optionalAccount= this.accountRepository.findByCustomerId(accountRequestDto.customerId());

        if (optionalAccount.isPresent()) {
            throw new ResourceAlreadyExistsException(String.format("Account already exists for customer with id: %d", accountRequestDto.customerId()));
        }

        AccountEntity newAccountEntity= this.accountMapper.toEntity(accountRequestDto);
        this.accountRepository.save(newAccountEntity);
    }

    @Override
    public AccountResponseDto updateAccountById(Long id, AccountRequestDto accountRequestDto) {
        // check if account even exists by such id
        AccountEntity existingAccountEntity= this.accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Account not found with id: %d", id)));

        if (accountRequestDto.accountType() != null) {
            existingAccountEntity.setAccountType(accountRequestDto.accountType());
        }

        if (accountRequestDto.branchAddress() != null) {
            existingAccountEntity.setBranchAddress(accountRequestDto.branchAddress());
        }

        if (accountRequestDto.customerId() != null) {
            // check if customer even exists by such id
            this.customerRepository.findById(accountRequestDto.customerId())
                    .orElseThrow(() -> new ResourceNotFoundException(String.format("Customer not found with id: %d", accountRequestDto.customerId())));

            // check if account already exists for such customer id
            Optional<AccountEntity> optionalAccount= this.accountRepository.findByCustomerId(accountRequestDto.customerId());

            if (optionalAccount.isPresent()) {
                throw new ResourceAlreadyExistsException(String.format("Account already exists for customer with id: %d", accountRequestDto.customerId()));
            }

            existingAccountEntity.setCustomerId(accountRequestDto.customerId());
        }

        AccountEntity savedAccountEntity= this.accountRepository.save(existingAccountEntity);
        return this.accountMapper.toResponseDto(savedAccountEntity);
    }

    @Override
    public void deleteAccount(Long id) {
        // check if account even exists by such id
        AccountEntity existingAccountEntity= this.accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Account not found with id: %d", id)));

        this.accountRepository.delete(existingAccountEntity);
    }
}
