package com.prueba.fondoBGT.domain.port.in;

import com.prueba.fondoBGT.domain.model.Fund;

import java.util.List;

public interface GetFundUseCase {

    Fund getById(String id);

    List<Fund> getAll();
}
