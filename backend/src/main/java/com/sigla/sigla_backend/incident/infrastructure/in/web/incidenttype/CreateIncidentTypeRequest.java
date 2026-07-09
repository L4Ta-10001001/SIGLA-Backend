package com.sigla.sigla_backend.incident.infrastructure.in.web.incidenttype;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateIncidentTypeRequest(

        @NotBlank(message = "El nombre del tipo de incidencia es obligatorio")
        @Size(max = 100, message = "El nombre del tipo de incidencia no debe superar 100 caracteres")
        String name,

        @NotBlank(message = "La descripcion del tipo de incidencia es obligatoria")
        @Size(max = 255, message = "La descripcion del tipo de incidencia no debe superar 255 caracteres")
        String description
) {}
