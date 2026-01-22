package com.rishubank.card_management_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;
    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private Long accountId;

    @Column(nullable = false, unique = true)
    private String cardNumber;

    @Column(nullable = false)
    private String cardType; // DEBIT, CREDIT, PREPAID

    @Column(nullable = false)
    private String cardNetwork; // VISA, MASTERCARD, AMEX

    @Column(nullable = false)
    private String cvv;

    @Column(nullable = false)
    private LocalDate expiryDate;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal creditLimit;

    @Column(precision = 12, scale = 2)
    private BigDecimal usedLimit;

    @Column(nullable = false)
    private String status; // ACTIVE, BLOCKED, EXPIRED, CLOSED

    @Column(nullable = false)
    private LocalDate issueDate;

    private LocalDate blockDate;

    @Column(nullable = false)
    private Boolean isNfc = false;

    @Column(nullable = false)
    private Boolean isInternational = false;

}

