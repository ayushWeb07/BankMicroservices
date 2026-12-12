package com.app.loans.controllers;

import com.app.loans.dtos.ClientResponseDto;
import com.app.loans.dtos.loans.LoanRequestDto;
import com.app.loans.dtos.loans.LoanResponseDto;
import com.app.loans.dtos.loans.UpdateLoanDto;
import com.app.loans.services.ILoanService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/loans", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
@Validated
public class LoanController {
    private final ILoanService loanService;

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

    @GetMapping
    public ResponseEntity<List<LoanResponseDto>> findAllLoans() {
        List<LoanResponseDto> loans = this.loanService.findAllLoans();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(loans);
    }

    @GetMapping("/search")
    public ResponseEntity<LoanResponseDto> findLoanByNumber(@RequestParam @NotBlank(message = "Loan number is required") @Size(min = 3, max = 100, message = "Car number must have 3-100 characters") String loanNumber) {
        LoanResponseDto loanResponse= this.loanService.findLoanByNumber(loanNumber);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(loanResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponseDto> findLoanById(@PathVariable("id") @Positive Long id) {
        LoanResponseDto loanResponse= this.loanService.findLoanById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(loanResponse);
    }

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
