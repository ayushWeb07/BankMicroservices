package com.app.loans.dtos.loans;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateLoanDto(
        @Size(min = 3, max = 100, message = "Loan number must have 3-100 characters")
        String loanNumber,

        @Size(min = 3, max = 100, message = "Loan type must have 3-100 characters")
        String loanType,

        @Positive(message = "Total loan must be positive")
        Long totalLoan,

        @Positive(message = "Amount paid must be positive")
        Long amountPaid,

        @Positive(message = "Outstanding amount must be positive")
        Long outstandingAmount
) { }
