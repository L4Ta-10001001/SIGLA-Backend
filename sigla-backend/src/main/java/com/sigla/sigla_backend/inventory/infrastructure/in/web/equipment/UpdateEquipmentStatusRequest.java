package com.sigla.sigla_backend.inventory.infrastructure.in.web.equipment;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateEquipmentStatusRequest(

        @NotNull(message = "El estado del equipo es obligatorio")
        EquipmentStatus status
) {}
