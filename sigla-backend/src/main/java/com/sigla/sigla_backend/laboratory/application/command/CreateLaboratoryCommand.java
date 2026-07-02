package com.sigla.sigla_backend.laboratory.application.command;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;

public record CreateLaboratoryCommand(
        String code,
        String name,
        LaboratoryType type,
        int capacity
) {}