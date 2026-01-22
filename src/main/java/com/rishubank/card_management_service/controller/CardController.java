package com.rishubank.card_management_service.controller;

import com.rishubank.card_management_service.dto.CardDTO;
import com.rishubank.card_management_service.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CardController {
    private final CardService cardService;
    @PostMapping
    public ResponseEntity<CardDTO> createCard(@RequestBody CardDTO dto) {
        CardDTO created = cardService.createCard(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{cardId}")
    public ResponseEntity<CardDTO> getCard(@PathVariable Long cardId) {
        CardDTO card = cardService.getCardById(cardId);
        return ResponseEntity.ok(card);
    }

    @GetMapping("/number/{cardNumber}")
    public ResponseEntity<CardDTO> getCardByNumber(@PathVariable String cardNumber) {
        CardDTO card = cardService.getCardByNumber(cardNumber);
        return ResponseEntity.ok(card);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<CardDTO>> getCustomerCards(@PathVariable Long customerId) {
        List<CardDTO> cards = cardService.getCardsByCustomerId(customerId);
        return ResponseEntity.ok(cards);
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<CardDTO>> getAccountCards(@PathVariable Long accountId) {
        List<CardDTO> cards = cardService.getCardsByAccountId(accountId);
        return ResponseEntity.ok(cards);
    }

    @GetMapping
    public ResponseEntity<List<CardDTO>> getAllCards() {
        List<CardDTO> cards = cardService.getAllCards();
        return ResponseEntity.ok(cards);
    }

    @PutMapping("/{cardId}/used-limit")
    public ResponseEntity<CardDTO> updateCardUsedLimit(
            @PathVariable Long cardId,
            @RequestParam BigDecimal amount) {
        CardDTO updated = cardService.updateCardUsedLimit(cardId, amount);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{cardId}/block")
    public ResponseEntity<CardDTO> blockCard(@PathVariable Long cardId) {
        CardDTO updated = cardService.blockCard(cardId);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{cardId}/status/{status}")
    public ResponseEntity<CardDTO> updateCardStatus(
            @PathVariable Long cardId,
            @PathVariable String status) {
        CardDTO updated = cardService.updateCardStatus(cardId, status);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{cardId}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long cardId) {
        cardService.deleteCard(cardId);
        return ResponseEntity.noContent().build();
    }

}

