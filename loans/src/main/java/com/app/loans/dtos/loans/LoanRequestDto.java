package com.app.loans.dtos.loans;

public record LoanRequestDto(
        String loanNumber,
        String loanType,
        Long totalLoan,
        Long amountPaid,
        Long outstandingAmount
) { }
