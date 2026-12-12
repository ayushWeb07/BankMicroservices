package com.app.cards.dtos.cards;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.cards.entities.CardEntity}
 */
@Schema(
        name = "Card Request Payload",
        description = "Request payload for creating a new card"
)
public record CardRequestDto(
        @Schema(description = "Number of the card", example = "1212")
        @NotBlank(message = "Car number is required")
        @Size(min = 3, max = 100, message = "Car number must have 3-100 characters")
        String cardNumber,

        @Schema(description = "Type of the card", example = "master card")
        @NotBlank(message = "Car type is required")
        @Size(min = 3, max = 100, message = "Car type must have 3-100 characters")
        String cardType,

        @Schema(description = "Total limit of the card", example = "1000")
        @NotNull(message = "Total limit is required")
        @Positive(message = "Total limit must be positive")
        Long totalLimit,

        @Schema(description = "Amount used till now", example = "800")
        @NotNull(message = "Amount used is required")
        @Positive(message = "Amount used must be positive")
        Long amountUsed,

        @Schema(description = "Available amount remaining in the card", example = "200")
        @NotNull(message = "Available amount is required")
        @Positive(message = "Available amount must be positive")
        Long availableAmount
) implements Serializable { }