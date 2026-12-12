package com.app.cards.services;

import com.app.cards.dtos.cards.CardRequestDto;
import com.app.cards.dtos.cards.CardResponseDto;
import com.app.cards.dtos.cards.UpdateCardDto;

import java.util.List;

public interface ICardService {
    List<CardResponseDto> findAllCards();
    CardResponseDto findCardById(Long id);
    CardResponseDto findCardByNumber(String cardNumber);
    List<CardResponseDto> findAllCardsByCustomerEmail(String customerEmail);
    void createCard(CardRequestDto cardRequestDto);
    void updateCardById(Long id, UpdateCardDto updateCardDto);
    void deleteCard(Long id);
}
