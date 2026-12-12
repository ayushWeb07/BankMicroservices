package com.app.loans.dtos.loans;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.loans.entities.LoanEntity}
 */
@Schema(
        name = "Loan Response",
        description = "Response containing the loan details"
)
public record LoanResponseDto(
        @Schema(description = "ID of the loan", example = "200")
        Long id,

        @Schema(description = "Customer email for the loan", example = "ayush@doe.com")
        String customerEmail,

        @Schema(description = "Number of the loan", example = "1212")
        String loanNumber,

        @Schema(description = "Type of the loan", example = "education")
        String loanType,

        @Schema(description = "Total loan amount", example = "1000")
        Long totalLoan,

        @Schema(description = "Amount paid till now", example = "800")
        Long amountPaid,

        @Schema(description = "Outstanding amount remaining of the loan", example = "200")
        Long outstandingAmount,

        @Schema(description = "Creation timestamp of the record", example = "2026-12-12T10:00:00")
        Instant createdAt,

        @Schema(description = "Updation timestamp of the record", example = "2026-12-12T10:00:00")
        Instant updatedAt) implements Serializable { }