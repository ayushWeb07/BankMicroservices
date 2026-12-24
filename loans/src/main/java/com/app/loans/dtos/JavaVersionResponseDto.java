package com.app.loans.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
@Schema(
        name = "Java Response Response",
        description = "Response containing the java info being used"
)
public record JavaVersionResponseDto(
        @Schema(description = "Version of the java being used", example = "corretto-25.0.5")
        String javaVersion
) implements Serializable { }