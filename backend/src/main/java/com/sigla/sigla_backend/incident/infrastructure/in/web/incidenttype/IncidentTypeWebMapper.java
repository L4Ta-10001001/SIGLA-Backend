package com.sigla.sigla_backend.incident.infrastructure.in.web.incidenttype;

import com.sigla.sigla_backend.incident.application.incidenttype.command.CreateIncidentTypeCommand;
import com.sigla.sigla_backend.incident.application.incidenttype.command.UpdateIncidentTypeCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class IncidentTypeWebMapper {

    public CreateIncidentTypeCommand toCommand(CreateIncidentTypeRequest request) {
        return new CreateIncidentTypeCommand(request.name(), request.description());
    }

    public UpdateIncidentTypeCommand toCommand(UUID id, UpdateIncidentTypeRequest request) {
        return new UpdateIncidentTypeCommand(id, request.name(), request.description());
    }
}
