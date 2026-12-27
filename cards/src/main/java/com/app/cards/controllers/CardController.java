package com.app.cards.controllers;

import com.app.cards.dtos.ClientResponseDto;
import com.app.cards.dtos.cards.CardRequestDto;
import com.app.cards.dtos.cards.CardResponseDto;
import com.app.cards.dtos.cards.UpdateCardDto;
import com.app.cards.services.ICardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/cards", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@Tag(name = "Cards Rest API", description = "CRUD operations related to Cards")
public class CardController {
    private final ICardService cardService;
    private final Logger logger;

    public CardController(ICardService cardService) {
        this.cardService= cardService;
        this.logger= LoggerFactory.getLogger(CardController.class);
    }

    @Operation(summary = "Create a Card", description = "Create and validate card by taking input from request body")
    @ApiResponse(
            responseCode = "201",
            description = "Successfully created the new card"
    )
    @PostMapping
    public ResponseEntity<ClientResponseDto> createCard(@Valid @RequestBody CardRequestDto cardRequestDto) {
        this.cardService.createCard(cardRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.CREATED.toString(),
                "Successfully created the new card"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientResponse);
    }


    @Operation(summary = "Find all Cards", description = "Fetch all the cards")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched all the cards"
    )
    @GetMapping
    public ResponseEntity<List<CardResponseDto>> findAllCards() {
        List<CardResponseDto> cards = this.cardService.findAllCards();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cards);
    }


    @Operation(summary = "Search Card by number", description = "Fetch a single card by card number")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched the card by number"
    )
    @GetMapping("/search-by-card-number")
    public ResponseEntity<CardResponseDto> findCardByNumber(@RequestParam @NotBlank(message = "Car number is required") @Size(min = 3, max = 100, message = "Car number must have 3-100 characters") String cardNumber) {
        CardResponseDto cardResponse= this.cardService.findCardByNumber(cardNumber);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cardResponse);
    }


    @Operation(summary = "Fetch Cards by Customer Email", description = "Fetch all the cards by customer email")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched all the cards by customer emai;"
    )
    @GetMapping("/search-by-customer-email")
    public ResponseEntity<List<CardResponseDto>> findAllCardsByCustomerEmail(@RequestParam @Size(min = 3, max = 50, message = "Customer email must have 3-50 characters") @Email(message = "Email must be in valid format") String customerEmail, @RequestHeader("correlation-id") String correlationId) {
        this.logger.debug("correlation-id: {}", correlationId);
        List<CardResponseDto> cards= this.cardService.findAllCardsByCustomerEmail(customerEmail);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cards);
    }

    @Operation(summary = "Find Card by Id", description = "Fetch a single card by id from request params")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched the card by id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<CardResponseDto> findCardById(@PathVariable("id") @Positive Long id) {
        CardResponseDto cardResponse= this.cardService.findCardById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cardResponse);
    }

    @Operation(summary = "Update Card by Id", description = "Partially update card by id, taking input from request body")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully updated the existing card"
    )
    @PatchMapping("/{id}")
    public ResponseEntity<ClientResponseDto> updateCardById(@PathVariable("id") @Positive Long id, @Valid @RequestBody UpdateCardDto updateCardDto) {
        this.cardService.updateCardById(id, updateCardDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully updated the existing card"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @Operation(summary = "Delete Card by Id", description = "Delete card by id from request params")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully deleted the card"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<ClientResponseDto> deleteCard(@PathVariable("id") @Positive Long id) {
        this.cardService.deleteCard(id);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully deleted the card"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }
}
