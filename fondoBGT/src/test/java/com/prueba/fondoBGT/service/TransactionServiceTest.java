package com.prueba.fondoBGT.service;

import com.prueba.fondoBGT.application.service.TransactionService;
import com.prueba.fondoBGT.domain.model.Fund;
import com.prueba.fondoBGT.domain.model.Transaction;
import com.prueba.fondoBGT.domain.port.out.FundRepositoryPort;
import com.prueba.fondoBGT.domain.port.out.TransactionRepositoryPort;
import com.prueba.fondoBGT.shared.exception.BusinessException;
import com.prueba.fondoBGT.shared.exception.NotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {

    @Mock
    private TransactionRepositoryPort transactionRepository;

    @Mock
    private FundRepositoryPort fundRepository;

    @InjectMocks
    private TransactionService transactionService;

    @Test
    void shouldCreateTransactionSuccessfully() {

        Transaction t = new Transaction();
        t.setFundId("1");
        t.setAmount(100.0);

        when(fundRepository.findById("1"))
                .thenReturn(Optional.of(new Fund()));

        when(transactionRepository.save(any()))
                .thenReturn(t);

        Transaction result = transactionService.create(t);

        assertNotNull(result);
        assertNotNull(result.getDate());

        verify(transactionRepository).save(any());
    }

    @Test
    void shouldThrowWhenFundDoesNotExist() {

        Transaction t = new Transaction();
        t.setFundId("999");

        when(fundRepository.findById("999"))
                .thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> {
            transactionService.create(t);
        });

        verify(transactionRepository, never()).save(any());
    }

    @Test
    void shouldThrowWhenAmountIsInvalid() {

        Transaction t = new Transaction();
        t.setFundId("1");
        t.setAmount(-10.0);

        when(fundRepository.findById("1"))
                .thenReturn(Optional.of(new Fund()));

        assertThrows(BusinessException.class, () -> {
            transactionService.create(t);
        });

        verify(transactionRepository, never()).save(any());
    }

    @Test
    void shouldReturnTransactionsByFund() {

        when(transactionRepository.findByFundId("1"))
                .thenReturn(List.of(new Transaction(), new Transaction()));

        List<Transaction> result = transactionService.getByFund("1");

        assertEquals(2, result.size());
    }
}
