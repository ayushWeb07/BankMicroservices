package com.app.accounts.dtos.accounts;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.accounts.entities.AccountEntity}
 */
@Schema(
        name = "Account Response",
        description = "Response containing the account details"
)
public record AccountResponseDto(
        @Schema(description = "ID of the account", example = "1")
        Long id,

        @Schema(description = "Type of the account", example = "savings")
        String accountType,

        @Schema(description = "Address of the bank branch", example = "Hyderabad")
        String branchAddress,

        @Schema(description = "ID of the customer", example = "1")
        Long customerId,

        @Schema(description = "Creation timestamp of the record", example = "2026-12-12T10:00:00")
        Instant createdAt,

        @Schema(description = "Updation timestamp of the record", example = "2026-12-12T10:00:00")
        Instant updatedAt)
implements Serializable { }