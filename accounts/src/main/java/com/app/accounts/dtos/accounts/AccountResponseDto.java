package com.app.accounts.dtos.accounts;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link com.app.accounts.entities.AccountEntity}
 */
public record AccountResponseDto(
        Long id,
        String accountType,
        String branchAddress,
        Long customerId,
        Instant createdAt,
        Instant updatedAt)
implements Serializable { }