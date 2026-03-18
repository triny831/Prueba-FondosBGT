package com.prueba.fondoBGT.infrastructure.repository.mapper;

import com.prueba.fondoBGT.domain.model.Fund;
import com.prueba.fondoBGT.infrastructure.repository.controller.dto.FundRequestDTO;
import com.prueba.fondoBGT.infrastructure.repository.controller.dto.FundResponseDTO;

public class FundDTOMapper {

    public static Fund toDomain(FundRequestDTO dto) {
        Fund fund = new Fund();
        fund.setName(dto.getName());
        fund.setMinimunAmount(dto.getMinimunAmount());
        fund.setCategory(dto.getCategory());
        return fund;
    }

    public static FundResponseDTO toResponse(Fund fund) {
        FundResponseDTO dto = new FundResponseDTO();
        dto.setId(fund.getId());
        dto.setName(fund.getName());
        dto.setMinimunAmount(fund.getMinimunAmount());
        dto.setCategory(fund.getCategory());
        return dto;
    }
}
