package com.sigla.sigla_backend.laboratory.application.command;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;
import java.util.UUID;

public record UpdateLaboratoryCommand(
        UUID id,
        UUID facultyId,
        String code,
        String name,
        LaboratoryType type,
        int capacity
) {}
