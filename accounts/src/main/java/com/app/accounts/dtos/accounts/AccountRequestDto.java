package com.app.accounts.dtos.accounts;

import jakarta.validation.constraints.*;

import java.io.Serializable;

public record AccountRequestDto (
    @NotBlank(message = "Account type is required")
    @Size(min = 3, max = 100, message = "Account type must have 3-100 characters")
    String accountType,

    @NotBlank(message = "Branch address is required")
    @Size(min = 25, max = 200, message = "Branch address must have 25-200 characters")
    String branchAddress,

    @NotNull(message = "Customer id is required")
    @Positive(message = "Customer id must be positive")
    Long customerId
) implements Serializable { }
