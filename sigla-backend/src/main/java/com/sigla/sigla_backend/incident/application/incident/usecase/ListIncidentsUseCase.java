package com.sigla.sigla_backend.incident.application.incident.usecase;

import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.domain.model.IncidentPriority;
import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;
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
    public List<IncidentResponse> execute(IncidentStatus status, IncidentPriority priority) {
        return repository.findAll().stream()
                .filter(incident -> status == null || incident.status() == status)
                .filter(incident -> priority == null || incident.priority() == priority)
                .map(IncidentResponse::from)
                .toList();
    }
}
