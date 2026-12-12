package com.app.cards.mappers;

import com.app.cards.dtos.cards.CardRequestDto;
import com.app.cards.dtos.cards.CardResponseDto;
import com.app.cards.entities.CardEntity;
import org.springframework.stereotype.Component;

@Component
public class CardMapper {
    public CardEntity toEntity(CardRequestDto cardRequestDto) {
        CardEntity cardEntity= new CardEntity();

        cardEntity.setCustomerEmail(cardRequestDto.customerEmail());
        cardEntity.setCardNumber(cardRequestDto.cardNumber());
        cardEntity.setCardType(cardRequestDto.cardType());
        cardEntity.setTotalLimit(cardRequestDto.totalLimit());
        cardEntity.setAmountUsed(cardRequestDto.amountUsed());
        cardEntity.setAvailableAmount(cardRequestDto.availableAmount());

        return cardEntity;
    }

    public CardResponseDto toResponseDto(CardEntity cardEntity) {
        return new CardResponseDto(
                cardEntity.getId(),
                cardEntity.getCustomerEmail(),
                cardEntity.getCardNumber(),
                cardEntity.getCardType(),
                cardEntity.getTotalLimit(),
                cardEntity.getAmountUsed(),
                cardEntity.getAvailableAmount(),
                cardEntity.getCreatedAt(),
                cardEntity.getUpdatedAt()
        );
    }
}
