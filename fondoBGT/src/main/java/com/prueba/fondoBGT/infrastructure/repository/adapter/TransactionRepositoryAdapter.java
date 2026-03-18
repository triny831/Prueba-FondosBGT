package com.prueba.fondoBGT.infrastructure.repository.adapter;

import com.prueba.fondoBGT.domain.model.Transaction;
import com.prueba.fondoBGT.domain.port.out.TransactionRepositoryPort;
import com.prueba.fondoBGT.infrastructure.repository.TransactionMongoRepository;
import com.prueba.fondoBGT.infrastructure.repository.mapper.TransactionMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionRepositoryAdapter implements TransactionRepositoryPort {

    private final TransactionMongoRepository repository;

    public TransactionRepositoryAdapter(TransactionMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        return TransactionMapper.toDomain(
                repository.save(TransactionMapper.toEntity(transaction))
        );
    }

    @Override
    public List<Transaction> findByFundId(String fundId) {
        return repository.findByFundId(fundId)
                .stream()
                .map(TransactionMapper::toDomain)
                .toList();
    }
}
