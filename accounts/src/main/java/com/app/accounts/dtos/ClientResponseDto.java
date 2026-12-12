package com.app.accounts.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.http.HttpStatus;

import java.io.Serializable;

@Schema(
        name = "Client Response",
        description = "Response containing the basic details"
)
public record ClientResponseDto(
    @Schema(description = "Status code of the response", example = "200 OK")
    String statusCode,

    @Schema(description = "Message of the response", example = "Successfully fetched all the records")
    String message
) implements Serializable { }
