package com.prueba.fondoBGT.infrastructure.repository.mapper;

import com.prueba.fondoBGT.domain.model.Fund;
import com.prueba.fondoBGT.infrastructure.repository.entity.FundEntity;

public class FundMapper {

    public static Fund toDomain(FundEntity entity) {
        Fund fund = new Fund();
        fund.setId(entity.getId());
        fund.setName(entity.getName());
        fund.setMinimunAmount(entity.getMinimunAmount());
        fund.setCategory(entity.getCategory());
        return fund;
    }

    public static FundEntity toEntity(Fund fund) {
        FundEntity entity = new FundEntity();
        entity.setId(fund.getId());
        entity.setName(fund.getName());
        entity.setMinimunAmount(fund.getMinimunAmount());
        entity.setCategory(fund.getCategory());
        return entity;
    }
}
