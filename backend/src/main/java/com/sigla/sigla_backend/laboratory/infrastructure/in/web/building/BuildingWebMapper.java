package com.sigla.sigla_backend.laboratory.infrastructure.in.web.building;

import com.sigla.sigla_backend.laboratory.application.building.command.CreateBuildingCommand;
import com.sigla.sigla_backend.laboratory.application.building.command.UpdateBuildingCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class BuildingWebMapper {

    public CreateBuildingCommand toCommand(CreateBuildingRequest request) {
        return new CreateBuildingCommand(request.name(), request.description(), request.totalFloors());
    }

    public UpdateBuildingCommand toCommand(UUID id, UpdateBuildingRequest request) {
        return new UpdateBuildingCommand(id, request.name(), request.description(), request.totalFloors());
    }
}
