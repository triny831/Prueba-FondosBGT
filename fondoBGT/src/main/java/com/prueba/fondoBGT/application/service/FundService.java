package com.prueba.fondoBGT.application.service;

import com.prueba.fondoBGT.domain.model.Fund;
import com.prueba.fondoBGT.domain.port.in.CreateFundUseCase;
import com.prueba.fondoBGT.domain.port.in.GetFundUseCase;
import com.prueba.fondoBGT.domain.port.out.FundRepositoryPort;
import com.prueba.fondoBGT.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FundService implements CreateFundUseCase, GetFundUseCase {

    private final FundRepositoryPort fundRepository;

    public FundService(FundRepositoryPort fundRepository) {
        this.fundRepository = fundRepository;
    }

    @Override
    public Fund getById(String id) {
        return fundRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Fund not found with id " + id));
    }

    @Override
    public List<Fund> getAll() {
        return fundRepository.findAll();
    }

    @Override
    public Fund create(Fund fund) {
        if (fund.getMinimunAmount() <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }
        return fundRepository.save(fund);
    }
}
