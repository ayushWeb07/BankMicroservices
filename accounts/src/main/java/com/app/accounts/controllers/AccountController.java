package com.app.accounts.controllers;

import com.app.accounts.dtos.ClientResponseDto;
import com.app.accounts.dtos.accounts.AccountRequestDto;
import com.app.accounts.dtos.accounts.AccountResponseDto;
import com.app.accounts.services.accounts.IAccountService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/accounts", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
@Validated
public class AccountController {
    private final IAccountService accountService;

    @PostMapping
    public ResponseEntity<ClientResponseDto> createAccount(@Valid @RequestBody AccountRequestDto accountRequestDto) {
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
    public ResponseEntity<AccountResponseDto> findAccountById(@PathVariable("id") @Positive Long id) {
        AccountResponseDto accountResponse= this.accountService.findAccountById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountResponse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ClientResponseDto> updateAccountById(@PathVariable("id") @Positive Long id, @Valid @RequestBody AccountRequestDto accountRequestDto) {
        this.accountService.updateAccountById(id, accountRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully updated the existing account"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ClientResponseDto> deleteAccount(@PathVariable("id") @Positive Long id) {
        this.accountService.deleteAccount(id);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully deleted the account"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }
}
