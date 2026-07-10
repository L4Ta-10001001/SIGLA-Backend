package com.sigla.sigla_backend.laboratory.infrastructure.in.web.building;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateBuildingRequest(
        @NotBlank(message = "El nombre del edificio es obligatorio")
        @Size(max = 100, message = "El nombre del edificio no debe superar 100 caracteres")
        String name,

        @Size(max = 255, message = "La descripcion del edificio no debe superar 255 caracteres")
        String description,

        @Min(value = 1, message = "La cantidad de pisos del edificio debe ser mayor que cero")
        Integer totalFloors
) {}
