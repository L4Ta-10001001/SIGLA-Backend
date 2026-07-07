package com.sigla.sigla_backend.incident.application.incident.usecase;

import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.domain.exception.IncidentNotFoundException;
import com.sigla.sigla_backend.incident.domain.repository.IncidentRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetIncidentUseCase {

    private final IncidentRepository repository;

    public GetIncidentUseCase(IncidentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public IncidentResponse execute(UUID id) {
        return repository.findById(IncidentId.of(id))
                .map(IncidentResponse::from)
                .orElseThrow(() -> new IncidentNotFoundException(id.toString()));
    }
}
