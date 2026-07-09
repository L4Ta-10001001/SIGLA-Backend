package com.sigla.sigla_backend.inventory.infrastructure.in.web.workstation;

import com.sigla.sigla_backend.inventory.application.workstation.command.CreateWorkstationCommand;
import com.sigla.sigla_backend.inventory.application.workstation.command.UpdateWorkstationCommand;
import com.sigla.sigla_backend.inventory.application.workstation.command.UpdateWorkstationStatusCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class WorkstationWebMapper {

    public CreateWorkstationCommand toCommand(CreateWorkstationRequest request) {
        return new CreateWorkstationCommand(
                request.laboratoryId(),
                request.code(),
                request.rowNumber(),
                request.columnNumber()
        );
    }

    public UpdateWorkstationCommand toCommand(UUID id, UpdateWorkstationRequest request) {
        return new UpdateWorkstationCommand(
                id,
                request.laboratoryId(),
                request.code(),
                request.rowNumber(),
                request.columnNumber()
        );
    }

    public UpdateWorkstationStatusCommand toCommand(UUID id, UpdateWorkstationStatusRequest request) {
        return new UpdateWorkstationStatusCommand(id, request.status());
    }
}
