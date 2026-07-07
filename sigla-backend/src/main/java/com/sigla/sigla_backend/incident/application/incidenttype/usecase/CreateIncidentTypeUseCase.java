package com.sigla.sigla_backend.incident.application.incidenttype.usecase;

import com.sigla.sigla_backend.incident.application.incidenttype.command.CreateIncidentTypeCommand;
import com.sigla.sigla_backend.incident.application.incidenttype.dto.IncidentTypeResponse;
import com.sigla.sigla_backend.incident.domain.exception.IncidentTypeAlreadyExistsException;
import com.sigla.sigla_backend.incident.domain.model.IncidentType;
import com.sigla.sigla_backend.incident.domain.repository.IncidentTypeRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeName;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateIncidentTypeUseCase {

    private final IncidentTypeRepository repository;

    public CreateIncidentTypeUseCase(IncidentTypeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public IncidentTypeResponse execute(CreateIncidentTypeCommand command) {
        if (repository.existsByName(new IncidentTypeName(command.name()))) {
            throw new IncidentTypeAlreadyExistsException(command.name());
        }

        return IncidentTypeResponse.from(repository.save(
                IncidentType.create(command.name(), command.description())));
    }
}
