package com.app.cards.dtos.cards;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.cards.entities.CardEntity}
 */
@Schema(
        name = "Card Response",
        description = "Response containing the card details"
)
public record CardResponseDto(
        @Schema(description = "ID of the card", example = "1")
        Long id,

        @Schema(description = "Customer email for the card", example = "ayush@doe.com")
        String customerEmail,

        @Schema(description = "Number of the card", example = "1212")
        String cardNumber,

        @Schema(description = "Type of the card", example = "master card")
        String cardType,

        @Schema(description = "Total limit of the card", example = "1000")
        Long totalLimit,

        @Schema(description = "Amount used till now", example = "800")
        Long amountUsed,

        @Schema(description = "Available amount remaining in the card", example = "200")
        Long availableAmount,

        @Schema(description = "Creation timestamp of the record", example = "2026-12-12T10:00:00")
        Instant createdAt,

        @Schema(description = "Updation timestamp of the record", example = "2026-12-12T10:00:00")
        Instant updatedAt) implements Serializable { }