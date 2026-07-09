package com.sigla.sigla_backend.incident.infrastructure.in.web.incident;

import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChangeIncidentStatusRequest(

        @NotNull(message = "El estado de la incidencia es obligatorio")
        IncidentStatus status,

        @Size(max = 2000, message = "La solucion de la incidencia no debe superar 2000 caracteres")
        String solution
) {}
