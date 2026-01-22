package com.rishubank.card_management_service.repository;


import com.rishubank.card_management_service.entity.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<CardEntity, Long> {
    Optional<CardEntity> findByCardNumber(String cardNumber);
    List<CardEntity> findByCustomerId(Long customerId);
    List<CardEntity> findByAccountId(Long accountId);
    List<CardEntity> findByStatus(String status);
    List<CardEntity> findByCardType(String cardType);
}

