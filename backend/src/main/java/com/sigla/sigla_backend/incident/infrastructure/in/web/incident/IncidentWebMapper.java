package com.sigla.sigla_backend.incident.infrastructure.in.web.incident;

import com.sigla.sigla_backend.incident.application.incident.command.ChangeIncidentStatusCommand;
import com.sigla.sigla_backend.incident.application.incident.command.CreateIncidentCommand;
import com.sigla.sigla_backend.incident.application.incident.command.UpdateIncidentCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class IncidentWebMapper {

    public CreateIncidentCommand toCommand(CreateIncidentRequest request) {
        return new CreateIncidentCommand(
                request.laboratoryId(),
                request.equipmentId(),
                request.workstationId(),
                request.typeId(),
                request.code(),
                request.description(),
                request.severity(),
                request.priority(),
                request.institutionalEmail(),
                request.reportKind()
        );
    }

    public UpdateIncidentCommand toCommand(UUID id, UpdateIncidentRequest request) {
        return new UpdateIncidentCommand(
                id,
                request.laboratoryId(),
                request.equipmentId(),
                request.workstationId(),
                request.typeId(),
                request.code(),
                request.description(),
                request.severity(),
                request.priority(),
                request.institutionalEmail(),
                request.reportKind()
        );
    }

    public ChangeIncidentStatusCommand toCommand(UUID id, ChangeIncidentStatusRequest request) {
        return new ChangeIncidentStatusCommand(id, request.status(), request.solution());
    }
}
