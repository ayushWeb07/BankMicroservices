package com.app.accounts.dtos.customers;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.accounts.entities.CustomerEntity}
 */
public record CustomerResponseDto(
        Long id,
        String name,
        String email,
        Instant createdAt,
        Instant updatedAt)
implements Serializable { }