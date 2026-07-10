package com.sigla.sigla_backend.laboratory.infrastructure.in.web.laboratory;

import com.sigla.sigla_backend.laboratory.application.command.CreateLaboratoryCommand;
import com.sigla.sigla_backend.laboratory.application.command.UpdateLaboratoryCommand;
import com.sigla.sigla_backend.laboratory.application.command.UpdateLaboratoryStatusCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class LaboratoryWebMapper {

    public CreateLaboratoryCommand toCommand(CreateLaboratoryRequest request) {
        return new CreateLaboratoryCommand(
                request.facultyId(), request.categoryId(), request.code(), request.name(), request.capacity(),
                request.buildingId(), request.floor(), request.locationDescription());
    }

    public UpdateLaboratoryCommand toCommand(UUID id, UpdateLaboratoryRequest request) {
        return new UpdateLaboratoryCommand(
                id, request.facultyId(), request.categoryId(), request.code(), request.name(), request.capacity(),
                request.buildingId(), request.floor(), request.locationDescription());
    }

    public UpdateLaboratoryStatusCommand toCommand(UUID id, UpdateLaboratoryStatusRequest request) {
        return new UpdateLaboratoryStatusCommand(id, request.status());
    }
}
