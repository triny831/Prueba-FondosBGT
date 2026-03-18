package com.prueba.fondoBGT.domain.port.in;

import com.prueba.fondoBGT.domain.model.Transaction;

import java.util.List;

public interface GetTransactionUseCase {

    List<Transaction> getByFund(String fundId);
}
