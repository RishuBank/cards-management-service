package com.rishubank.card_management_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CardDTO {
    private Long cardId;
    private Long customerId;
    private Long accountId;
    private String cardNumber;
    private String cardType;
    private String cardNetwork;
    private String cvv;
    private LocalDate expiryDate;
    private BigDecimal creditLimit;
    private BigDecimal usedLimit;
    private String status;
    private LocalDate issueDate;
    private LocalDate blockDate;
    private Boolean isNfc;
    private Boolean isInternational;
}

