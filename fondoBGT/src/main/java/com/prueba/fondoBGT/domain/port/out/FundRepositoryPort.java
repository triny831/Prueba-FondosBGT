package com.prueba.fondoBGT.domain.port.out;

import com.prueba.fondoBGT.domain.model.Fund;

import java.util.List;
import java.util.Optional;

public interface FundRepositoryPort {

    Fund save(Fund fund);

    Optional<Fund> findById(String id);

    List<Fund> findAll();
}
