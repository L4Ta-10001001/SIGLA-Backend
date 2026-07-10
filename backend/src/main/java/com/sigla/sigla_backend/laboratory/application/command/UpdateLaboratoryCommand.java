package com.sigla.sigla_backend.laboratory.application.command;

import java.util.UUID;

public record UpdateLaboratoryCommand(
        UUID id,
        UUID facultyId,
        UUID categoryId,
        String code,
        String name,
        int capacity,
        UUID buildingId,
        Integer floor,
        String locationDescription
) {}
