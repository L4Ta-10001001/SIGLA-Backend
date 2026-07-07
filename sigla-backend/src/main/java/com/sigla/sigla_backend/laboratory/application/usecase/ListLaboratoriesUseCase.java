package com.sigla.sigla_backend.laboratory.application.usecase;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;

import java.util.List;
import java.util.UUID;

@Service
public class ListLaboratoriesUseCase {

    private final LaboratoryRepository repository;

    public ListLaboratoriesUseCase(LaboratoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<LaboratoryResponse> execute(LaboratoryStatus status, UUID categoryUuid, UUID facultyUuid) {
        if (facultyUuid != null) {
            return repository.findByFacultyId(FacultyId.from(facultyUuid)).stream().map(LaboratoryResponse::from).toList();
        }
        if (status != null) return repository.findByStatus(status).stream().map(LaboratoryResponse::from).toList();
        if (categoryUuid != null) return repository.findByCategoryId(LaboratoryCategoryId.of(categoryUuid)).stream()
                .map(LaboratoryResponse::from).toList();
        return repository.findAll().stream().map(LaboratoryResponse::from).toList();
    }
}
