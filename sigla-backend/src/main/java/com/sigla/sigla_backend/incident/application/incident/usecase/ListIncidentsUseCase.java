package com.sigla.sigla_backend.incident.application.incident.usecase;

import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.domain.repository.IncidentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListIncidentsUseCase {

    private final IncidentRepository repository;

    public ListIncidentsUseCase(IncidentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<IncidentResponse> execute() {
        return repository.findAll().stream()
                .map(IncidentResponse::from)
                .toList();
    }
}
