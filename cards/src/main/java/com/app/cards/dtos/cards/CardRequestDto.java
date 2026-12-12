package com.app.cards.dtos.cards;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.cards.entities.CardEntity}
 */
public record CardRequestDto(
        @NotBlank(message = "Car number is required")
        @Size(min = 3, max = 100, message = "Car number must have 3-100 characters")
        String cardNumber,

        @NotBlank(message = "Car type is required")
        @Size(min = 3, max = 100, message = "Car type must have 3-100 characters")
        String cardType,

        @NotNull(message = "Total limit is required")
        @Positive(message = "Total limit must be positive")
        Long totalLimit,

        @NotNull(message = "Amount used is required")
        @Positive(message = "Amount used must be positive")
        Long amountUsed,

        @NotNull(message = "Available amount is required")
        @Positive(message = "Available amount must be positive")
        Long availableAmount
) implements Serializable { }