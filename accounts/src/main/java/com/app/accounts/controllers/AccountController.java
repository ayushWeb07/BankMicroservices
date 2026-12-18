package com.app.accounts.controllers;

import com.app.accounts.dtos.BuildInfoResponseDto;
import com.app.accounts.dtos.ClientResponseDto;
import com.app.accounts.dtos.accounts.AccountRequestDto;
import com.app.accounts.dtos.accounts.AccountResponseDto;
import com.app.accounts.services.accounts.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/accounts", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@Tag(name = "Accounts Rest API", description = "CRUD operations related to Accounts")
public class AccountController {
    private final IAccountService accountService;

    public AccountController(IAccountService accountService) {
        this.accountService= accountService;
    }

    @Value("${build.version}")
    private String buildVersion;

    @Operation(summary = "Create an Account", description = "Create and validate account by taking input from request body")
    @ApiResponse(
            responseCode = "201",
            description = "Successfully created the new account"
    )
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


    @Operation(summary = "Find all Accounts", description = "Fetch all the accounts")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched all the accounts"
    )
    @GetMapping
    public ResponseEntity<List<AccountResponseDto>> findAllAccounts() {
        List<AccountResponseDto> accounts = this.accountService.findAllAccounts();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accounts);
    }


    @Operation(summary = "Find Account by Id", description = "Fetch a single account by id from request params")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched the account by id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDto> findAccountById(@PathVariable("id") @Positive Long id) {
        AccountResponseDto accountResponse= this.accountService.findAccountById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountResponse);
    }


    @Operation(summary = "Update Account by Id", description = "Partially update account by id, taking input from request body")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully updated the existing account"
    )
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


    @Operation(summary = "Delete Account by Id", description = "Delete account by id from request params")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully deleted the account"
    )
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

    @Operation(summary = "Fetch the Build Info", description = "Fetches the build info of the microservice")
    @ApiResponse(
            responseCode = "200",
            description = "Build version: vX.X.X"
    )
    @GetMapping("/build-info")
    public ResponseEntity<BuildInfoResponseDto> fetchBuildInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new BuildInfoResponseDto(this.buildVersion));
    }

}
