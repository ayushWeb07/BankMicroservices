package com.app.accounts.dtos.accounts;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.io.Serializable;

@Schema(
        name = "Account Request Payload",
        description = "Request payload for creating a new account"
)
public record AccountRequestDto (
    @Schema(description = "Type of the account", example = "savings")
    @NotBlank(message = "Account type is required")
    @Size(min = 3, max = 100, message = "Account type must have 3-100 characters")
    String accountType,

    @Schema(description = "Address of the bank branch", example = "Hyderabad")
    @NotBlank(message = "Branch address is required")
    @Size(min = 25, max = 200, message = "Branch address must have 25-200 characters")
    String branchAddress,

    @Schema(description = "ID of the customer", example = "1")
    @NotNull(message = "Customer id is required")
    @Positive(message = "Customer id must be positive")
    Long customerId
) implements Serializable { }
