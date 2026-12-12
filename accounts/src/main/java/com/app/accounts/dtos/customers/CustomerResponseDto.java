package com.app.accounts.dtos.customers;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.accounts.entities.CustomerEntity}
 */
@Schema(
        name = "Customer Response",
        description = "Response containing the customer details"
)
public record CustomerResponseDto(
        @Schema(description = "ID of the customer", example = "1")
        Long id,

        @Schema(description = "Name of the customer", example = "John doe")
        String name,

        @Schema(description = "Email of the customer", example = "john@doe.com")
        String email,

        @Schema(description = "Creation timestamp of the record", example = "2026-12-12T10:00:00")
        Instant createdAt,

        @Schema(description = "Updation timestamp of the record", example = "2026-12-12T10:00:00")
        Instant updatedAt)
implements Serializable { }