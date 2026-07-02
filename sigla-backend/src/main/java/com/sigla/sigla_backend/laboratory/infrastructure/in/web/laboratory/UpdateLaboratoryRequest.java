package com.sigla.sigla_backend.laboratory.infrastructure.in.web.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record UpdateLaboratoryRequest(

        @NotNull(message = "La facultad del laboratorio es obligatoria")
        UUID facultyId,

        @NotBlank(message = "El codigo del laboratorio es obligatorio")
        @Size(max = 20, message = "El codigo del laboratorio no debe superar 20 caracteres")
        String code,

        @NotBlank(message = "El nombre del laboratorio es obligatorio")
        @Size(max = 100, message = "El nombre del laboratorio no debe superar 100 caracteres")
        String name,

        @NotNull(message = "El tipo de laboratorio es obligatorio")
        LaboratoryType type,

        @Min(value = 1, message = "La capacidad maxima del laboratorio debe ser mayor que cero")
        int capacity
) {}
