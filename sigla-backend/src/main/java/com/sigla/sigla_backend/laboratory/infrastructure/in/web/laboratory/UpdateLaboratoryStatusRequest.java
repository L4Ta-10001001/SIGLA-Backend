package com.sigla.sigla_backend.laboratory.infrastructure.in.web.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateLaboratoryStatusRequest(
        @NotNull(message = "Status is required")
        LaboratoryStatus status
) {}