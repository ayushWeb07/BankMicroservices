package com.app.loans.dtos.loans;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(
        name = "Loan Request Payload",
        description = "Request payload for creating a new loan"
)
public record LoanRequestDto(
        @Schema(description = "Customer email for the loan", example = "ayush@doe.com")
        @NotBlank(message = "Customer email is required")
        @Size(min = 3, max = 50, message = "Customer email must have 3-50 characters")
        @Email(message = "Email must be in valid format")
        String customerEmail,

        @Schema(description = "Number of the loan", example = "1212")
        @NotBlank(message = "Loan number is required")
        @Size(min = 3, max = 100, message = "Loan number must have 3-100 characters")
        String loanNumber,

        @Schema(description = "Type of the loan", example = "education")
        @NotBlank(message = "Loan type is required")
        @Size(min = 3, max = 100, message = "Loan type must have 3-100 characters")
        String loanType,

        @Schema(description = "Total loan amount", example = "1000")
        @NotNull(message = "Total loan is required")
        @Positive(message = "Total loan must be positive")
        Long totalLoan,

        @Schema(description = "Amount paid till now", example = "800")
        @NotNull(message = "Amount paid is required")
        @Positive(message = "Amount paid must be positive")
        Long amountPaid,

        @Schema(description = "Outstanding amount remaining of the loan", example = "200")
        @NotNull(message = "Outstanding amount is required")
        @Positive(message = "Outstanding amount must be positive")
        Long outstandingAmount
) { }
