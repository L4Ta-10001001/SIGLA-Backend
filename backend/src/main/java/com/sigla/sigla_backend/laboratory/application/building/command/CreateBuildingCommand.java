package com.sigla.sigla_backend.laboratory.application.building.command;

public record CreateBuildingCommand(
        String name,
        String description,
        Integer totalFloors
) {}
