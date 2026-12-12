package com.app.loans.dtos.loans;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.loans.entities.LoanEntity}
 */
public record LoanResponseDto(
        Long id,
        String loanNumber,
        String loanType,
        Long totalLoan,
        Long amountPaid,
        Long outstandingAmount,
        Instant createdAt,
        Instant updatedAt) implements Serializable { }