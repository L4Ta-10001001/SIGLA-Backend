package com.sigla.sigla_backend.laboratory.application.category.command;

import java.util.UUID;

public record UpdateLaboratoryCategoryCommand(
        UUID id,
        String name,
        String description
) {}
