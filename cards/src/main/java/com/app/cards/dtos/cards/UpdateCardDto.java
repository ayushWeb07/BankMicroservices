package com.app.cards.dtos.cards;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.io.Serializable;

/**
 * DTO for {@link com.app.cards.entities.CardEntity}
 */
@Schema(
        name = "Card Update Payload",
        description = "Request payload for updating an existing Card"
)
public record UpdateCardDto(
        @Schema(description = "Customer email for the card", example = "ayush@doe.com")
        @Size(min = 3, max = 50, message = "Customer email must have 3-50 characters")
        @Email(message = "Email must be in valid format")
        String customerEmail,

        @Schema(description = "Number of the card", example = "1212")
        @Size(min = 3, max = 100, message = "Car number must have 3-100 characters")
        String cardNumber,

        @Schema(description = "Type of the card", example = "master card")
        @Size(min = 3, max = 100, message = "Car type must have 3-100 characters")
        String cardType,

        @Schema(description = "Total limit of the card", example = "1000")
        @Positive(message = "Total limit must be positive")
        Long totalLimit,

        @Schema(description = "Amount used till now", example = "800")
        @Positive(message = "Amount used must be positive")
        Long amountUsed,

        @Schema(description = "Available amount remaining in the card", example = "200")
        @Positive(message = "Available amount must be positive")
        Long availableAmount
) implements Serializable { }