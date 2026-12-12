package com.app.cards.dtos;

import java.time.LocalDateTime;

public record ErrorResponseDto(
        String errorCode,
        String message,
        String apiPath,
        LocalDateTime timestamp
) { }
