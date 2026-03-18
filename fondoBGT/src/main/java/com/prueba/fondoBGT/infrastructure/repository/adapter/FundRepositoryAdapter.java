package com.prueba.fondoBGT.infrastructure.repository.adapter;

import com.prueba.fondoBGT.domain.model.Fund;
import com.prueba.fondoBGT.domain.port.out.FundRepositoryPort;
import com.prueba.fondoBGT.infrastructure.repository.FundMongoRepository;
import com.prueba.fondoBGT.infrastructure.repository.mapper.FundMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class FundRepositoryAdapter implements FundRepositoryPort {

    private final FundMongoRepository repository;

    public FundRepositoryAdapter(FundMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Fund save(Fund fund) {
        return FundMapper.toDomain(
                repository.save(FundMapper.toEntity(fund)));
    }

    @Override
    public Optional<Fund> findById(String id) {
        return repository.findById(id)
                .map(FundMapper::toDomain);
    }

    @Override
    public List<Fund> findAll() {
        return repository.findAll()
                .stream()
                .map(FundMapper::toDomain)
                .toList();
    }
}
