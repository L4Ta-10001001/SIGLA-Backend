package com.sigla.sigla_backend.inventory.infrastructure.in.web.equipment;

import com.sigla.sigla_backend.inventory.application.equipment.command.CreateEquipmentCommand;
import com.sigla.sigla_backend.inventory.application.equipment.command.UpdateEquipmentCommand;
import com.sigla.sigla_backend.inventory.application.equipment.command.UpdateEquipmentStatusCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class EquipmentWebMapper {

    public CreateEquipmentCommand toCommand(CreateEquipmentRequest request) {
        return new CreateEquipmentCommand(
                request.laboratoryId(),
                request.workstationId(),
                request.categoryId(),
                request.code(),
                request.name()
        );
    }

    public UpdateEquipmentCommand toCommand(UUID id, UpdateEquipmentRequest request) {
        return new UpdateEquipmentCommand(
                id,
                request.laboratoryId(),
                request.workstationId(),
                request.categoryId(),
                request.code(),
                request.name()
        );
    }

    public UpdateEquipmentStatusCommand toCommand(UUID id, UpdateEquipmentStatusRequest request) {
        return new UpdateEquipmentStatusCommand(id, request.status());
    }
}
