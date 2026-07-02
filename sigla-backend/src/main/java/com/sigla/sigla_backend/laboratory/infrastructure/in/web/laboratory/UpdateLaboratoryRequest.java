package com.sigla.sigla_backend.laboratory.infrastructure.in.web.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateLaboratoryRequest(

        @NotBlank(message = "Code is required")
        @Size(max = 20, message = "Code cannot exceed 20 characters")
        String code,

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name cannot exceed 100 characters")
        String name,

        @NotNull(message = "Type is required")
        LaboratoryType type,

        @Min(value = 1, message = "Capacity must be at least 1")
        int capacity
) {}