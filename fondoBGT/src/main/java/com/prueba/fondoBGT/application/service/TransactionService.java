package com.prueba.fondoBGT.application.service;

import com.prueba.fondoBGT.domain.model.Transaction;
import com.prueba.fondoBGT.domain.port.in.CreateTransactionUseCase;
import com.prueba.fondoBGT.domain.port.in.GetTransactionUseCase;
import com.prueba.fondoBGT.domain.port.out.FundRepositoryPort;
import com.prueba.fondoBGT.domain.port.out.TransactionRepositoryPort;
import com.prueba.fondoBGT.shared.exception.BusinessException;
import com.prueba.fondoBGT.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService implements CreateTransactionUseCase, GetTransactionUseCase {

    private final TransactionRepositoryPort transactionRepository;
    private final FundRepositoryPort fundRepository;

    public TransactionService(TransactionRepositoryPort transactionRepository, FundRepositoryPort fundRepository) {
        this.transactionRepository = transactionRepository;
        this.fundRepository = fundRepository;
    }


    @Override
    public Transaction create(Transaction transaction) {

        fundRepository.findById(transaction.getFundId())
                .orElseThrow(() -> new NotFoundException(
                        "Fund not found with id " + transaction.getFundId()
                ));

        if (transaction.getAmount() <= 0) {
            throw new BusinessException("Transaction amount must be greater than 0");
        }

        transaction.setDate(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getByFund(String fundId) {

        return transactionRepository.findByFundId(fundId);
    }

}
