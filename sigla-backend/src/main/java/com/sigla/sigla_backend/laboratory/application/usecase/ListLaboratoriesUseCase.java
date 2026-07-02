package com.sigla.sigla_backend.laboratory.application.usecase;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;

import java.util.List;

@Service
public class ListLaboratoriesUseCase {

    private final LaboratoryRepository repository;

    public ListLaboratoriesUseCase(LaboratoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<LaboratoryResponse> execute(LaboratoryStatus status, LaboratoryType type) {
        if (status != null) return repository.findByStatus(status).stream().map(LaboratoryResponse::from).toList();
        if (type != null)   return repository.findByType(type).stream().map(LaboratoryResponse::from).toList();
        return repository.findAll().stream().map(LaboratoryResponse::from).toList();
    }
}