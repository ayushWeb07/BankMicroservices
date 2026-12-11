package com.app.accounts.dtos.accounts;

import java.io.Serializable;

public record AccountRequestDto (
    String accountType,
    String branchAddress,
    Long customerId
) implements Serializable { }
