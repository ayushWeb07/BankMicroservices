package com.app.accounts.dtos;

import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ErrorResponseDto(
    HttpStatus errorCode,
    String message,
    String apiPath,
    LocalDateTime timestamp
) implements Serializable { }
