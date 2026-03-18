package com.prueba.fondoBGT.domain.port.in;

import com.prueba.fondoBGT.domain.model.Transaction;

public interface CreateTransactionUseCase {

    Transaction create(Transaction transaction);
}
