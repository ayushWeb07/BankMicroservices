package com.app.cards.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "Client Response",
        description = "Response containing the basic details"
)
public record ClientResponseDto(
        @Schema(description = "Status code of the response", example = "200 OK")
        String statusCode,

        @Schema(description = "Message of the response", example = "Successfully fetched all the records")
        String message
) { }
