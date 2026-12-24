package com.app.loans.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

@Schema(
        name = "Service Info Response",
        description = "Response containing the service info"
)
public record ServiceInfoResponseDto(
        @Schema(description = "Name of the service", example = "dummy-service")
        String serviceName,

        @Schema(description = "Version of the service", example = "v0.0.1")
        String serviceVersion
) implements Serializable { }