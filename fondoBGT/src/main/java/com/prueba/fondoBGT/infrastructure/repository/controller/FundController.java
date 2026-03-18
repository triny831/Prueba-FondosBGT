package com.prueba.fondoBGT.infrastructure.repository.controller;

import com.prueba.fondoBGT.domain.model.Fund;
import com.prueba.fondoBGT.domain.port.in.CreateFundUseCase;
import com.prueba.fondoBGT.domain.port.in.GetFundUseCase;
import com.prueba.fondoBGT.infrastructure.repository.controller.dto.FundRequestDTO;
import com.prueba.fondoBGT.infrastructure.repository.controller.dto.FundResponseDTO;
import com.prueba.fondoBGT.infrastructure.repository.mapper.FundDTOMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funds")
public class FundController {

    private final CreateFundUseCase createFundUseCase;
    private final GetFundUseCase getFundUseCase;

    public FundController(CreateFundUseCase createFundUseCase, GetFundUseCase getFundUseCase) {
        this.createFundUseCase = createFundUseCase;
        this.getFundUseCase = getFundUseCase;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<FundResponseDTO> create(@Valid @RequestBody FundRequestDTO request) {
        Fund fund = createFundUseCase.create(
                FundDTOMapper.toDomain(request)
        );
        return ResponseEntity.ok(FundDTOMapper.toResponse(fund));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FundResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(
                FundDTOMapper.toResponse(
                        getFundUseCase.getById(id)
                )
        );
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public ResponseEntity<List<FundResponseDTO>> getAll() {
        return ResponseEntity.ok(
                getFundUseCase.getAll()
                        .stream()
                        .map(FundDTOMapper::toResponse)
                        .toList()
        );
    }
}
