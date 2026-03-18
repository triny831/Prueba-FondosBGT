package com.prueba.fondoBGT.infrastructure.repository.controller;

import com.prueba.fondoBGT.domain.model.Transaction;
import com.prueba.fondoBGT.domain.port.in.CreateTransactionUseCase;
import com.prueba.fondoBGT.domain.port.in.GetTransactionUseCase;
import com.prueba.fondoBGT.infrastructure.repository.controller.dto.TransactionRequestDTO;
import com.prueba.fondoBGT.infrastructure.repository.controller.dto.TransactionResponseDTO;
import com.prueba.fondoBGT.infrastructure.repository.mapper.TransactionDTOMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final CreateTransactionUseCase createTransactionUseCase;
    private final GetTransactionUseCase getTransactionUseCase;

    public TransactionController(CreateTransactionUseCase createTransactionUseCase, GetTransactionUseCase getTransactionUseCase) {
        this.createTransactionUseCase = createTransactionUseCase;
        this.getTransactionUseCase = getTransactionUseCase;
    }

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<TransactionResponseDTO> create(
            @Valid @RequestBody TransactionRequestDTO request
    ) {
        Transaction t = createTransactionUseCase.create(
                TransactionDTOMapper.toDomain(request)
        );

        return ResponseEntity.ok(
                TransactionDTOMapper.toResponse(t)
        );
    }

    @GetMapping("/fund/{fundId}")
    public ResponseEntity<List<TransactionResponseDTO>> getByFund(
            @PathVariable String fundId
    ) {
        return ResponseEntity.ok(
                getTransactionUseCase.getByFund(fundId)
                        .stream()
                        .map(TransactionDTOMapper::toResponse)
                        .toList()
        );
    }
}
