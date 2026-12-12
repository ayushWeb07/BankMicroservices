package com.app.cards.dtos.cards;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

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
        @Schema(description = "Customer email for the card", example = "ayush@doe.com")
        @NotBlank(message = "Customer email is required")
        @Size(min = 3, max = 50, message = "Customer email must have 3-50 characters")
        @Email(message = "Email must be in valid format")
        String customerEmail,

        @Schema(description = "Number of the card", example = "1212")
        @NotBlank(message = "Card number is required")
        @Size(min = 3, max = 100, message = "Card number must have 3-100 characters")
        String cardNumber,

        @Schema(description = "Type of the card", example = "master card")
        @NotBlank(message = "Card type is required")
        @Size(min = 3, max = 100, message = "Card type must have 3-100 characters")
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