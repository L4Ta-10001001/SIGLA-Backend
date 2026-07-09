package com.sigla.sigla_backend.laboratory.infrastructure.in.web.category;

import com.sigla.sigla_backend.laboratory.application.category.command.CreateLaboratoryCategoryCommand;
import com.sigla.sigla_backend.laboratory.application.category.command.UpdateLaboratoryCategoryCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class LaboratoryCategoryWebMapper {

    public CreateLaboratoryCategoryCommand toCommand(CreateLaboratoryCategoryRequest request) {
        return new CreateLaboratoryCategoryCommand(request.name(), request.description());
    }

    public UpdateLaboratoryCategoryCommand toCommand(UUID id, UpdateLaboratoryCategoryRequest request) {
        return new UpdateLaboratoryCategoryCommand(id, request.name(), request.description());
    }
}
