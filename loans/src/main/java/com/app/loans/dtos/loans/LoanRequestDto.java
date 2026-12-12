package com.app.loans.dtos.loans;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record LoanRequestDto(
        @NotBlank(message = "Loan number is required")
        @Size(min = 3, max = 100, message = "Loan number must have 3-100 characters")
        String loanNumber,

        @NotBlank(message = "Loan type is required")
        @Size(min = 3, max = 100, message = "Loan type must have 3-100 characters")
        String loanType,

        @NotNull(message = "Total loan is required")
        @Positive(message = "Total loan must be positive")
        Long totalLoan,

        @NotNull(message = "Amount paid is required")
        @Positive(message = "Amount paid must be positive")
        Long amountPaid,

        @NotNull(message = "Outstanding amount is required")
        @Positive(message = "Outstanding amount must be positive")
        Long outstandingAmount
) { }
