package com.sigla.sigla_backend.incident.application.incident.usecase;

import com.sigla.sigla_backend.incident.application.incident.command.ChangeIncidentStatusCommand;
import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.domain.exception.IncidentNotFoundException;
import com.sigla.sigla_backend.incident.domain.repository.IncidentRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChangeIncidentStatusUseCase {

    private final IncidentRepository repository;

    public ChangeIncidentStatusUseCase(IncidentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public IncidentResponse execute(ChangeIncidentStatusCommand command) {
        var incident = repository.findById(IncidentId.of(command.id()))
                .orElseThrow(() -> new IncidentNotFoundException(command.id().toString()));

        incident.changeStatus(command.status(), command.solution());
        return IncidentResponse.from(repository.save(incident));
    }
}
