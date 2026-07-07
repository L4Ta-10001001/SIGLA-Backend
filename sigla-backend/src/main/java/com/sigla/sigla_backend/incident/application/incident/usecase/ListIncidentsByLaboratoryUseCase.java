package com.sigla.sigla_backend.incident.application.incident.usecase;

import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.domain.repository.IncidentRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ListIncidentsByLaboratoryUseCase {

    private final IncidentRepository repository;

    public ListIncidentsByLaboratoryUseCase(IncidentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<IncidentResponse> execute(UUID laboratoryId) {
        return repository.findByLaboratoryId(LaboratoryId.of(laboratoryId)).stream()
                .map(IncidentResponse::from)
                .toList();
    }
}
