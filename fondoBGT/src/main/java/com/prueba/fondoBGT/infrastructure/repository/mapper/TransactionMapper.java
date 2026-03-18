package com.prueba.fondoBGT.infrastructure.repository.mapper;

import com.prueba.fondoBGT.domain.model.Transaction;
import com.prueba.fondoBGT.infrastructure.repository.entity.TransactionEntity;

public class TransactionMapper {

    public static Transaction toDomain(TransactionEntity entity) {
        Transaction t = new Transaction();
        t.setId(entity.getId());
        t.setFundId(entity.getFundId());
        t.setAmount(entity.getAmount());
        t.setType(entity.getType());
        t.setDate(entity.getDate());
        return t;
    }

    public static TransactionEntity toEntity(Transaction t) {
        TransactionEntity e = new TransactionEntity();
        e.setId(t.getId());
        e.setFundId(t.getFundId());
        e.setAmount(t.getAmount());
        e.setType(t.getType());
        e.setDate(t.getDate());
        return e;
    }
}
