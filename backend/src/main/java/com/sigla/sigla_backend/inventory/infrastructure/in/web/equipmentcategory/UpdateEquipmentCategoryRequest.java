package com.sigla.sigla_backend.inventory.infrastructure.in.web.equipmentcategory;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategoryType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateEquipmentCategoryRequest(

        @NotBlank(message = "El nombre de la categoria de equipo es obligatorio")
        @Size(max = 100, message = "El nombre de la categoria de equipo no debe superar 100 caracteres")
        String name,

        @NotBlank(message = "La descripcion de la categoria de equipo es obligatoria")
        @Size(max = 255, message = "La descripcion de la categoria de equipo no debe superar 255 caracteres")
        String description,

        @NotNull(message = "El tipo de la categoria de equipo es obligatorio")
        EquipmentCategoryType type,

        boolean supportsSoftware
) {}
