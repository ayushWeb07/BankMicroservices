package com.app.accounts.controllers;

import com.app.accounts.dtos.ClientResponseDto;
import com.app.accounts.dtos.accounts.AccountRequestDto;
import com.app.accounts.dtos.accounts.AccountResponseDto;
import com.app.accounts.dtos.customers.CustomerRequestDto;
import com.app.accounts.dtos.customers.CustomerResponseDto;
import com.app.accounts.services.accounts.IAccountService;
import com.app.accounts.services.customers.ICustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/accounts", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
public class AccountController {
    private final IAccountService accountService;

    @PostMapping
    public ResponseEntity<ClientResponseDto> createAccount(@RequestBody AccountRequestDto accountRequestDto) {
        this.accountService.createAccount(accountRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
            HttpStatus.CREATED.toString(),
    "Successfully created the new account"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientResponse);
    }

    @GetMapping
    public ResponseEntity<List<AccountResponseDto>> findAllAccounts() {
        List<AccountResponseDto> accounts = this.accountService.findAllAccounts();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accounts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDto> findAccountById(@PathVariable("id") Long id) {
        AccountResponseDto accountResponse= this.accountService.findAccountById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountResponse);
    }
}
