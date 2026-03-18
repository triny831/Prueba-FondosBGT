package com.prueba.fondoBGT.infrastructure.repository.mapper;

import com.prueba.fondoBGT.domain.model.Transaction;
import com.prueba.fondoBGT.infrastructure.repository.controller.dto.TransactionRequestDTO;
import com.prueba.fondoBGT.infrastructure.repository.controller.dto.TransactionResponseDTO;

public class TransactionDTOMapper {

    public static Transaction toDomain(TransactionRequestDTO dto) {
        Transaction t = new Transaction();
        t.setFundId(dto.fundId);
        t.setAmount(dto.amount);
        t.setType(dto.type);
        return t;
    }

    public static TransactionResponseDTO toResponse(Transaction t) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.id = t.getId();
        dto.fundId = t.getFundId();
        dto.amount = t.getAmount();
        dto.type = t.getType();
        dto.date = t.getDate();
        return dto;
    }
}
