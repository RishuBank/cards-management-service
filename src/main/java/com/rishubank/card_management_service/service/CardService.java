package com.rishubank.card_management_service.service;


import com.rishubank.card_management_service.dto.CardDTO;
import com.rishubank.card_management_service.entity.CardEntity;
import com.rishubank.card_management_service.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CardService {
    private final CardRepository cardRepository;
    public CardDTO createCard(CardDTO dto) {
        CardEntity card = new CardEntity();
        card.setCustomerId(dto.getCustomerId());
        card.setAccountId(dto.getAccountId());
        card.setCardNumber(dto.getCardNumber());
        card.setCardType(dto.getCardType());
        card.setCardNetwork(dto.getCardNetwork());
        card.setCvv(dto.getCvv());
        card.setExpiryDate(dto.getExpiryDate());
        card.setCreditLimit(dto.getCreditLimit());
        card.setUsedLimit(dto.getUsedLimit() != null ? dto.getUsedLimit() : java.math.BigDecimal.ZERO);
        card.setStatus("ACTIVE");
        card.setIssueDate(LocalDate.now());
        card.setIsNfc(dto.getIsNfc());
        card.setIsInternational(dto.getIsInternational());

        CardEntity saved = cardRepository.save(card);
        return convertToDTO(saved);
    }

    public CardDTO getCardById(Long cardId) {
        CardEntity card = cardRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));
        return convertToDTO(card);
    }

    public CardDTO getCardByNumber(String cardNumber) {
        CardEntity card = cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new RuntimeException("Card not found"));
        return convertToDTO(card);
    }

    public List<CardDTO> getCardsByCustomerId(Long customerId) {
        return cardRepository.findByCustomerId(customerId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CardDTO> getCardsByAccountId(Long accountId) {
        return cardRepository.findByAccountId(accountId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CardDTO> getActiveCards() {
        return cardRepository.findByStatus("ACTIVE")
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CardDTO> getAllCards() {
        return cardRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CardDTO updateCardUsedLimit(Long cardId, java.math.BigDecimal amount) {
        CardEntity card = cardRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        java.math.BigDecimal newUsedLimit = card.getUsedLimit().add(amount);
        if (newUsedLimit.compareTo(card.getCreditLimit()) > 0) {
            throw new RuntimeException("Credit limit exceeded");
        }

        card.setUsedLimit(newUsedLimit);
        CardEntity updated = cardRepository.save(card);
        return convertToDTO(updated);
    }

    public CardDTO blockCard(Long cardId) {
        CardEntity card = cardRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        card.setStatus("BLOCKED");
        card.setBlockDate(LocalDate.now());

        CardEntity updated = cardRepository.save(card);
        return convertToDTO(updated);
    }

    public CardDTO updateCardStatus(Long cardId, String status) {
        CardEntity card = cardRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        card.setStatus(status);
        CardEntity updated = cardRepository.save(card);
        return convertToDTO(updated);
    }

    public void deleteCard(Long cardId) {
        cardRepository.deleteById(cardId);
    }

    private CardDTO convertToDTO(CardEntity card) {
        return new CardDTO(
                card.getCardId(),
                card.getCustomerId(),
                card.getAccountId(),
                card.getCardNumber(),
                card.getCardType(),
                card.getCardNetwork(),
                card.getCvv(),
                card.getExpiryDate(),
                card.getCreditLimit(),
                card.getUsedLimit(),
                card.getStatus(),
                card.getIssueDate(),
                card.getBlockDate(),
                card.getIsNfc(),
                card.getIsInternational()
        );
    }

}

