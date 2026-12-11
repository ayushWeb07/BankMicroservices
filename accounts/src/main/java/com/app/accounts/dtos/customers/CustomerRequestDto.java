package com.app.accounts.dtos.customers;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.accounts.entities.CustomerEntity}
 */
public record CustomerRequestDto(
        String name,
        String email)
implements Serializable { }