package com.sigla.sigla_backend.inventory.infrastructure.in.web.equipmentcategory;

import com.sigla.sigla_backend.inventory.application.equipmentcategory.command.CreateEquipmentCategoryCommand;
import com.sigla.sigla_backend.inventory.application.equipmentcategory.command.UpdateEquipmentCategoryCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class EquipmentCategoryWebMapper {

    public CreateEquipmentCategoryCommand toCommand(CreateEquipmentCategoryRequest request) {
        return new CreateEquipmentCategoryCommand(
                request.name(),
                request.description(),
                request.type(),
                request.supportsSoftware());
    }

    public UpdateEquipmentCategoryCommand toCommand(UUID id, UpdateEquipmentCategoryRequest request) {
        return new UpdateEquipmentCategoryCommand(
                id,
                request.name(),
                request.description(),
                request.type(),
                request.supportsSoftware());
    }
}
