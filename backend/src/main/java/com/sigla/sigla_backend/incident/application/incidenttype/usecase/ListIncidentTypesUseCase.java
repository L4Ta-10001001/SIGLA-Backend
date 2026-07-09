package com.sigla.sigla_backend.incident.application.incidenttype.usecase;

import com.sigla.sigla_backend.incident.application.incidenttype.dto.IncidentTypeResponse;
import com.sigla.sigla_backend.incident.domain.repository.IncidentTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListIncidentTypesUseCase {

    private final IncidentTypeRepository repository;

    public ListIncidentTypesUseCase(IncidentTypeRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<IncidentTypeResponse> execute() {
        return repository.findAll().stream()
                .map(IncidentTypeResponse::from)
                .toList();
    }
}
