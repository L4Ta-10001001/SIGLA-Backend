package com.sigla.sigla_backend.incident.application.incidenttype.usecase;

import com.sigla.sigla_backend.incident.application.incidenttype.command.UpdateIncidentTypeCommand;
import com.sigla.sigla_backend.incident.application.incidenttype.dto.IncidentTypeResponse;
import com.sigla.sigla_backend.incident.domain.exception.IncidentTypeAlreadyExistsException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentTypeNotFoundException;
import com.sigla.sigla_backend.incident.domain.repository.IncidentTypeRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeName;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateIncidentTypeUseCase {

    private final IncidentTypeRepository repository;

    public UpdateIncidentTypeUseCase(IncidentTypeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public IncidentTypeResponse execute(UpdateIncidentTypeCommand command) {
        var incidentTypeId = IncidentTypeId.of(command.id());
        var incidentType = repository.findById(incidentTypeId)
                .orElseThrow(() -> new IncidentTypeNotFoundException(command.id().toString()));

        if (repository.existsByNameExcludingId(new IncidentTypeName(command.name()), incidentTypeId)) {
            throw new IncidentTypeAlreadyExistsException(command.name());
        }

        incidentType.update(command.name(), command.description());
        return IncidentTypeResponse.from(repository.save(incidentType));
    }
}
