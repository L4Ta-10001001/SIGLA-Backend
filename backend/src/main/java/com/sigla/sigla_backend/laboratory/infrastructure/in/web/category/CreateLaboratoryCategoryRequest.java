package com.sigla.sigla_backend.laboratory.infrastructure.in.web.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateLaboratoryCategoryRequest(
        @NotBlank(message = "El nombre de la categoria de laboratorio es obligatorio")
        @Size(max = 100, message = "El nombre de la categoria de laboratorio no debe superar 100 caracteres")
        String name,

        @NotBlank(message = "La descripcion de la categoria de laboratorio es obligatoria")
        @Size(max = 255, message = "La descripcion de la categoria de laboratorio no debe superar 255 caracteres")
        String description
) {}
