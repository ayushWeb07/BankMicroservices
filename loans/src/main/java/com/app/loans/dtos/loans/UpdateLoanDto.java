package com.app.loans.dtos.loans;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(
        name = "Loan Update Payload",
        description = "Request payload for updating an existing loan"
)
public record UpdateLoanDto(
        @Schema(description = "Customer email for the loan", example = "ayush@doe.com")
        @Size(min = 3, max = 50, message = "Customer email must have 3-50 characters")
        @Email(message = "Email must be in valid format")
        String customerEmail,

        @Schema(description = "Number of the loan", example = "1212")
        @Size(min = 3, max = 100, message = "Loan number must have 3-100 characters")
        String loanNumber,

        @Schema(description = "Type of the loan", example = "education")
        @Size(min = 3, max = 100, message = "Loan type must have 3-100 characters")
        String loanType,

        @Schema(description = "Total loan amount", example = "1000")
        @Positive(message = "Total loan must be positive")
        Long totalLoan,

        @Schema(description = "Amount paid till now", example = "800")
        @Positive(message = "Amount paid must be positive")
        Long amountPaid,

        @Schema(description = "Outstanding amount remaining of the loan", example = "200")
        @Positive(message = "Outstanding amount must be positive")
        Long outstandingAmount
) { }
