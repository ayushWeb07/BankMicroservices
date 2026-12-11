package com.app.accounts.dtos.customers;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.accounts.entities.CustomerEntity}
 */
public record CustomerRequestDto(
        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 100, message = "Name must have 3-100 characters")
        String name,

        @NotBlank(message = "Email is required")
        @Size(min = 3, max = 100, message = "Email must have 3-50 characters")
        @Email(message = "Email must be in valid format")
        String email
) implements Serializable { }