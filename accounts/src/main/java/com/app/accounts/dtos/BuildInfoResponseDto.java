package com.app.accounts.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.accounts.entities.AccountEntity}
 */
@Schema(
        name = "Build Info Response",
        description = "Response containing the build info"
)
public record BuildInfoResponseDto(
        @Schema(description = "Version of the build", example = "v0.0.1")
        String buildVersion)
implements Serializable { }