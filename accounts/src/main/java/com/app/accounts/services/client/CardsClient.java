package com.app.accounts.services.client;

import com.app.accounts.dtos.cards.CardResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange("/api/cards")
public interface CardsClient {
    @GetExchange("/search-by-customer-email")
    ResponseEntity<List<CardResponseDto>> findAllCardsByCustomerEmail(@RequestParam String customerEmail, @RequestHeader("correlation-id") String correlationId);
}
