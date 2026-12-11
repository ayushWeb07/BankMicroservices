package com.app.accounts.dtos;

import org.springframework.http.HttpStatus;

import java.io.Serializable;

public record ClientResponseDto(
    String statusCode,
    String message
) implements Serializable { }
