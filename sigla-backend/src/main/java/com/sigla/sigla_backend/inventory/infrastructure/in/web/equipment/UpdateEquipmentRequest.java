package com.sigla.sigla_backend.inventory.infrastructure.in.web.equipment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateEquipmentRequest(

        @NotNull(message = "El laboratorio del equipo es obligatorio")
        UUID laboratoryId,

        UUID workstationId,

        @NotNull(message = "La categoria del equipo es obligatoria")
        UUID categoryId,

        @NotBlank(message = "El codigo del equipo es obligatorio")
        @Size(max = 30, message = "El codigo del equipo no debe superar 30 caracteres")
        String code,

        @NotBlank(message = "El nombre del equipo es obligatorio")
        @Size(max = 100, message = "El nombre del equipo no debe superar 100 caracteres")
        String name
) {}
