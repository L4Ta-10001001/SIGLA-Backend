package com.sigla.sigla_backend.laboratory.application.building.command;

import java.util.UUID;

public record UpdateBuildingCommand(
        UUID id,
        String name,
        String description,
        Integer totalFloors
) {}
