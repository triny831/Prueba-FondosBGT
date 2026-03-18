package com.prueba.fondoBGT.domain.port.in;

import com.prueba.fondoBGT.domain.model.Fund;

public interface CreateFundUseCase {

    Fund create(Fund fund);
}
