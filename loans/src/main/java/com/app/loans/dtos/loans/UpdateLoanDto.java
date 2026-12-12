package com.app.loans.dtos.loans;

public record UpdateLoanDto(
        String loanNumber,
        String loanType,
        Long totalLoan,
        Long amountPaid,
        Long outstandingAmount
) { }
