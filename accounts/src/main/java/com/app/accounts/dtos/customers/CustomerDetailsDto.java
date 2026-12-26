package com.app.accounts.dtos.customers;

import com.app.accounts.dtos.accounts.AccountResponseDto;
import com.app.accounts.dtos.cards.CardResponseDto;
import com.app.accounts.dtos.loans.LoanResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.List;

/**
 * DTO for {@link com.app.accounts.entities.CustomerEntity}
 */
@Schema(
        name = "Customer Response",
        description = "Response containing the customer details"
)
@NoArgsConstructor
@Getter
@Setter
public class CustomerDetailsDto {
        @Schema(description = "ID of the customer", example = "1")
        private Long id;

        @Schema(description = "Name of the customer", example = "John doe")
        private String name;

        @Schema(description = "Email of the customer", example = "john@doe.com")
        private String email;

        @Schema(description = "Account details of the customer")
        private AccountResponseDto account;

        @Schema(description = "Cards assigned to the customer")
        private List<CardResponseDto> cards;

        @Schema(description = "Loans taken by the customer")
        private List<LoanResponseDto> loans;
}