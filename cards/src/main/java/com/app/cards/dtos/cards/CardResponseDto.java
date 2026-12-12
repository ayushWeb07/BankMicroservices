package com.app.cards.dtos.cards;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.cards.entities.CardEntity}
 */
public record CardResponseDto(
        Long id,
        String cardNumber,
        String cardType,
        Long totalLimit,
        Long amountUsed,
        Long availableAmount,
        Instant createdAt,
        Instant updatedAt) implements Serializable { }