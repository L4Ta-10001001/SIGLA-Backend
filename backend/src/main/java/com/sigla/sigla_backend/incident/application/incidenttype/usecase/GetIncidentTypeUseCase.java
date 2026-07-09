package com.sigla.sigla_backend.incident.application.incidenttype.usecase;

import com.sigla.sigla_backend.incident.application.incidenttype.dto.IncidentTypeResponse;
import com.sigla.sigla_backend.incident.domain.exception.IncidentTypeNotFoundException;
import com.sigla.sigla_backend.incident.domain.repository.IncidentTypeRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetIncidentTypeUseCase {

    private final IncidentTypeRepository repository;

    public GetIncidentTypeUseCase(IncidentTypeRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public IncidentTypeResponse execute(UUID id) {
        return repository.findById(IncidentTypeId.of(id))
                .map(IncidentTypeResponse::from)
                .orElseThrow(() -> new IncidentTypeNotFoundException(id.toString()));
    }
}
