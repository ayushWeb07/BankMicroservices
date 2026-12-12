package com.app.cards.controllers;

import com.app.cards.dtos.ClientResponseDto;
import com.app.cards.dtos.cards.CardRequestDto;
import com.app.cards.dtos.cards.CardResponseDto;
import com.app.cards.dtos.cards.UpdateCardDto;
import com.app.cards.services.ICardService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/cards", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
@Validated
public class CardController {
    private final ICardService cardService;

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

    @GetMapping
    public ResponseEntity<List<CardResponseDto>> findAllCards() {
        List<CardResponseDto> cards = this.cardService.findAllCards();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cards);
    }

    @GetMapping("/search")
    public ResponseEntity<CardResponseDto> findCardByNumber(@RequestParam @NotBlank(message = "Car number is required") @Size(min = 3, max = 100, message = "Car number must have 3-100 characters") String cardNumber) {
        CardResponseDto cardResponse= this.cardService.findCardByNumber(cardNumber);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cardResponse);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CardResponseDto> findCardById(@PathVariable("id") @Positive Long id) {
        CardResponseDto cardResponse= this.cardService.findCardById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cardResponse);
    }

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
