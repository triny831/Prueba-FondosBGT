package com.prueba.fondoBGT.domain.port.out;

import com.prueba.fondoBGT.domain.model.Transaction;

import java.util.List;

public interface TransactionRepositoryPort {

    Transaction save(Transaction transaction);

    List<Transaction> findByFundId(String fundId);
}
