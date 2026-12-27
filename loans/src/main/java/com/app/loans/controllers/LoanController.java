package com.app.loans.controllers;

import com.app.loans.dtos.ClientResponseDto;
import com.app.loans.dtos.loans.LoanRequestDto;
import com.app.loans.dtos.loans.LoanResponseDto;
import com.app.loans.dtos.loans.UpdateLoanDto;
import com.app.loans.services.ILoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/loans", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@Tag(name = "Loans Rest API", description = "CRUD operations related to Loans")
public class LoanController {
    private final ILoanService loanService;
    private final Logger logger;

    public LoanController(ILoanService loanService) {
        this.loanService= loanService;
        this.logger= LoggerFactory.getLogger(LoanController.class);
    }

    @Operation(summary = "Create a Loan", description = "Create and validate loan by taking input from request body")
    @ApiResponse(
            responseCode = "201",
            description = "Successfully created the new loan"
    )
    @PostMapping
    public ResponseEntity<ClientResponseDto> createLoan(@Valid @RequestBody LoanRequestDto loanRequestDto) {
        this.loanService.createLoan(loanRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.CREATED.toString(),
                "Successfully created the new loan"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientResponse);
    }

    @Operation(summary = "Find all Loans", description = "Fetch all the loans")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched all the loans"
    )
    @GetMapping
    public ResponseEntity<List<LoanResponseDto>> findAllLoans() {
        List<LoanResponseDto> loans = this.loanService.findAllLoans();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(loans);
    }

    @Operation(summary = "Search Loan by number", description = "Fetch a single loan by loan number")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched the loan by number"
    )
    @GetMapping("/search-by-loan-number")
    public ResponseEntity<LoanResponseDto> findLoanByNumber(@RequestParam @NotBlank(message = "Loan number is required") @Size(min = 3, max = 100, message = "Car number must have 3-100 characters") String loanNumber) {
        LoanResponseDto loanResponse= this.loanService.findLoanByNumber(loanNumber);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(loanResponse);
    }

    @Operation(summary = "Fetch Loans by Customer Email", description = "Fetch all the loans by customer email")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched all the loans by customer email"
    )
    @GetMapping("/search-by-customer-email")
    public ResponseEntity<List<LoanResponseDto>> findAllLoansByCustomerEmail(@RequestParam @Size(min = 3, max = 50, message = "Customer email must have 3-50 characters") @Email(message = "Email must be in valid format") String customerEmail, @RequestHeader("correlation-id") String correlationId) {
        this.logger.debug("correlation-id: {}", correlationId);
        List<LoanResponseDto> loans= this.loanService.findAllLoansByCustomerEmail(customerEmail);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(loans);
    }

    @Operation(summary = "Find Loan by Id", description = "Fetch a single loan by id from request params")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched the loan by id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<LoanResponseDto> findLoanById(@PathVariable("id") @Positive Long id) {
        LoanResponseDto loanResponse= this.loanService.findLoanById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(loanResponse);
    }

    @Operation(summary = "Update Loan by Id", description = "Partially update loan by id, taking input from request body")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully updated the existing loan"
    )
    @PatchMapping("/{id}")
    public ResponseEntity<ClientResponseDto> updateLoanById(@PathVariable("id") @Positive Long id, @Valid @RequestBody UpdateLoanDto updateLoanDto) {
        this.loanService.updateLoanById(id, updateLoanDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully updated the existing loan"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @Operation(summary = "Delete Loan by Id", description = "Delete loan by id from request params")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully deleted the loan"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<ClientResponseDto> deleteLoan(@PathVariable("id") @Positive Long id) {
        this.loanService.deleteLoan(id);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully deleted the loan"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }
}
