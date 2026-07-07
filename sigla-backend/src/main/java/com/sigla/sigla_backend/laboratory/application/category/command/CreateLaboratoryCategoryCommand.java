package com.sigla.sigla_backend.laboratory.application.category.command;

public record CreateLaboratoryCategoryCommand(
        String name,
        String description
) {}
