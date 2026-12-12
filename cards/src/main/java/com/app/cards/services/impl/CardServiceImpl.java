package com.app.cards.services.impl;

import com.app.cards.dtos.cards.CardRequestDto;
import com.app.cards.dtos.cards.CardResponseDto;
import com.app.cards.dtos.cards.UpdateCardDto;
import com.app.cards.entities.CardEntity;
import com.app.cards.exceptions.ResourceAlreadyExistsException;
import com.app.cards.exceptions.ResourceNotFoundException;
import com.app.cards.mappers.CardMapper;
import com.app.cards.repositories.CardRepository;
import com.app.cards.services.ICardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements ICardService {
    private final CardRepository cardRepository;
    private final CardMapper cardMapper;

    @Override
    public List<CardResponseDto> findAllCards() {
        List<CardEntity> cardEntities = this.cardRepository.findAll();

        return cardEntities
                .stream()
                .map(this.cardMapper::toResponseDto)
                .toList();
    }

    @Override
    public CardResponseDto findCardById(Long id) {
        CardEntity cardEntity = this.cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Card not found with id: %d", id)));

        return this.cardMapper.toResponseDto(cardEntity);
    }

    @Override
    public CardResponseDto findCardByNumber(String cardNumber) {
        CardEntity cardEntity = this.cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Card not found with number: %s", cardNumber)));

        return this.cardMapper.toResponseDto(cardEntity);
    }

    @Override
    public List<CardResponseDto> findAllCardsByCustomerEmail(String customerEmail) {
        List<CardEntity> cardEntities = this.cardRepository.findAllByCustomerEmail(customerEmail);

        return cardEntities
                .stream()
                .map(this.cardMapper::toResponseDto)
                .toList();
    }

    @Override
    public void createCard(CardRequestDto cardRequestDto) {
        // check if card already exists by such cardNumber
        Optional<CardEntity> optionalCard= this.cardRepository.findByCardNumber(cardRequestDto.cardNumber());

        if (optionalCard.isPresent()) {
            throw new ResourceAlreadyExistsException(String.format("Card already exists with number: %s", cardRequestDto.cardNumber()));
        }

        CardEntity newCardEntity= this.cardMapper.toEntity(cardRequestDto);
        this.cardRepository.save(newCardEntity);
    }

    @Override
    public void updateCardById(Long id, UpdateCardDto updateCardDto) {
        // check if card even exists by such id
        CardEntity existingCardEntity = this.cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Card not found with id: %d", id)));

        if (updateCardDto.cardNumber() != null) {
            // check if card already exists by such cardNumber
            Optional<CardEntity> optionalCard= this.cardRepository.findByCardNumber(updateCardDto.cardNumber());

            if (optionalCard.isPresent()) {
                throw new ResourceAlreadyExistsException(String.format("Card already exists with number: %s", updateCardDto.cardNumber()));
            }

            existingCardEntity.setCardNumber(updateCardDto.cardNumber());
        }

        if (updateCardDto.cardType() != null) {
            existingCardEntity.setCardType(updateCardDto.cardType());
        }

        if (updateCardDto.totalLimit() != null) {
            existingCardEntity.setTotalLimit(updateCardDto.totalLimit());
        }

        if (updateCardDto.amountUsed() != null) {
            existingCardEntity.setAmountUsed(updateCardDto.amountUsed());
        }

        if (updateCardDto.availableAmount() != null) {
            existingCardEntity.setAvailableAmount(updateCardDto.availableAmount());
        }

        this.cardRepository.save(existingCardEntity);
    }

    @Override
    public void deleteCard(Long id) {
        CardEntity existingCardEntity = this.cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Card not found with id: %d", id)));

        this.cardRepository.delete(existingCardEntity);
    }
}
