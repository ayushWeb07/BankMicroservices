package com.app.accounts.controllers;

import com.app.accounts.dtos.AccountPropertiesDto;
import com.app.accounts.dtos.JavaVersionResponseDto;
import com.app.accounts.dtos.ServiceInfoResponseDto;
import com.app.accounts.dtos.ClientResponseDto;
import com.app.accounts.dtos.accounts.AccountRequestDto;
import com.app.accounts.dtos.accounts.AccountResponseDto;
import com.app.accounts.services.accounts.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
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
    private final String serviceVersion;
    private final String serviceName;
    private final Environment environment;
    private final AccountPropertiesDto accountProperties;

    public AccountController(IAccountService accountService, @Value("${service.name}") String serviceName, @Value("${service.version}") String serviceVersion, Environment environment, AccountPropertiesDto accountProperties) {
        this.accountService= accountService;
        this.serviceName= serviceName;
        this.serviceVersion= serviceVersion;
        this.environment= environment;
        this.accountProperties= accountProperties;
    }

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

    @Operation(summary = "Fetch the Service Info", description = "Fetches the info of the microservice")
    @ApiResponse(
            responseCode = "200",
            description = "Fetches the services info like the version and name"
    )
    @GetMapping("/service-info")
    public ResponseEntity<ServiceInfoResponseDto> fetchServiceInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ServiceInfoResponseDto(this.serviceName, this.serviceVersion));
    }

    @Operation(summary = "Fetch the Java Version", description = "Fetches the version of java being used in the microservice")
    @ApiResponse(
            responseCode = "200",
            description = "Fetches the java version"
    )
    @GetMapping("/java-version")
    public ResponseEntity<JavaVersionResponseDto> fetchJavaVersion() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new JavaVersionResponseDto(this.environment.getProperty("JAVA_HOME")));
    }

    @Operation(summary = "Fetch the Account Properties", description = "Fetches the account properties being used in the microservice")
    @ApiResponse(
            responseCode = "200",
            description = "Fetches the account properties"
    )
    @GetMapping("/account-properties")
    public ResponseEntity<AccountPropertiesDto> fetchAccountProperties() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.accountProperties);
    }
}
