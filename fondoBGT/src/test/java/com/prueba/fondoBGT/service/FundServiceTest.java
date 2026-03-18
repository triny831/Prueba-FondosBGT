package com.prueba.fondoBGT.service;

import com.prueba.fondoBGT.application.service.FundService;
import com.prueba.fondoBGT.domain.model.Fund;
import com.prueba.fondoBGT.domain.port.out.FundRepositoryPort;
import com.prueba.fondoBGT.shared.exception.BusinessException;
import com.prueba.fondoBGT.shared.exception.NotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FundServiceTest {

    @Mock
    private FundRepositoryPort fundRepository;

    @InjectMocks
    private FundService fundService;

    @Test
    void shouldCreateFundSuccessfully() {

        Fund fund = new Fund();
        fund.setName("Test Fund");
        fund.setMinimunAmount(100.0);

        when(fundRepository.save(any())).thenReturn(fund);

        Fund result = fundService.create(fund);

        assertNotNull(result);
        assertEquals("Test Fund", result.getName());

        verify(fundRepository).save(any());
    }

    @Test
    void shouldThrowExceptionWhenAmountIsZero() {

        Fund fund = new Fund();
        fund.setMinimunAmount(0.0);

        assertThrows(BusinessException.class, () -> {
            fundService.create(fund);
        });

        verify(fundRepository, never()).save(any());
    }

    @Test
    void shouldThrowNotFoundWhenFundDoesNotExist() {

        when(fundRepository.findById("1")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> {
            fundService.getById("1");
        });
    }
}
