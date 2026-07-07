package com.sigla.sigla_backend.incident.application.incidenttype.usecase;

import com.sigla.sigla_backend.incident.domain.exception.IncidentTypeHasIncidentsException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentTypeNotFoundException;
import com.sigla.sigla_backend.incident.domain.repository.IncidentTypeRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteIncidentTypeUseCase {

    private final IncidentTypeRepository repository;

    public DeleteIncidentTypeUseCase(IncidentTypeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        var incidentTypeId = IncidentTypeId.of(id);
        if (repository.findById(incidentTypeId).isEmpty()) {
            throw new IncidentTypeNotFoundException(id.toString());
        }
        if (repository.hasIncidents(incidentTypeId)) {
            throw new IncidentTypeHasIncidentsException(id.toString());
        }

        repository.deleteById(incidentTypeId);
    }
}
