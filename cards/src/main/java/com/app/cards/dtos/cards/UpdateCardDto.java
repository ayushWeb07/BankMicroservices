package com.app.cards.dtos.cards;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.io.Serializable;

/**
 * DTO for {@link com.app.cards.entities.CardEntity}
 */
public record UpdateCardDto(
        @Size(min = 3, max = 100, message = "Car number must have 3-100 characters")
        String cardNumber,

        @Size(min = 3, max = 100, message = "Car type must have 3-100 characters")
        String cardType,

        @Positive(message = "Total limit must be positive")
        Long totalLimit,

        @Positive(message = "Amount used must be positive")
        Long amountUsed,

        @Positive(message = "Available amount must be positive")
        Long availableAmount
) implements Serializable { }