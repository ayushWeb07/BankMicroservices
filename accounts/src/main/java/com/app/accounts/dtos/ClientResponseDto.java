package com.app.accounts.dtos;

import org.springframework.http.HttpStatus;

import java.io.Serializable;

public record ClientResponseDto(
    HttpStatus statusCode,
    String message
) implements Serializable { }
