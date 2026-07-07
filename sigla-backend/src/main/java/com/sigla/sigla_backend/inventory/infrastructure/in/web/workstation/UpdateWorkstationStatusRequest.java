package com.sigla.sigla_backend.inventory.infrastructure.in.web.workstation;

import com.sigla.sigla_backend.inventory.domain.model.WorkstationStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateWorkstationStatusRequest(

        @NotNull(message = "El estado del puesto de trabajo es obligatorio")
        WorkstationStatus status
) {}
