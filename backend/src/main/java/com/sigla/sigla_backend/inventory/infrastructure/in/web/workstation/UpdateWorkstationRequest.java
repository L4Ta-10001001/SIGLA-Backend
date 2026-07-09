package com.sigla.sigla_backend.inventory.infrastructure.in.web.workstation;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateWorkstationRequest(

        @NotNull(message = "El laboratorio del puesto de trabajo es obligatorio")
        UUID laboratoryId,

        @NotBlank(message = "El codigo del puesto de trabajo es obligatorio")
        @Size(max = 30, message = "El codigo del puesto de trabajo no debe superar 30 caracteres")
        String code,

        @Min(value = 1, message = "La fila del puesto de trabajo debe ser mayor que cero")
        int rowNumber,

        @Min(value = 1, message = "La columna del puesto de trabajo debe ser mayor que cero")
        int columnNumber
) {}
