package com.sigla.sigla_backend.incident.infrastructure.in.web.incident;

import com.sigla.sigla_backend.incident.domain.model.IncidentPriority;
import com.sigla.sigla_backend.incident.domain.model.IncidentReportKind;
import com.sigla.sigla_backend.incident.domain.model.IncidentSeverity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateIncidentRequest(

        @NotNull(message = "El laboratorio de la incidencia es obligatorio")
        UUID laboratoryId,

        UUID equipmentId,

        UUID workstationId,

        @NotNull(message = "El tipo de la incidencia es obligatorio")
        UUID typeId,

        @NotBlank(message = "El codigo de la incidencia es obligatorio")
        @Size(max = 30, message = "El codigo de la incidencia no debe superar 30 caracteres")
        String code,

        @NotBlank(message = "La descripcion de la incidencia es obligatoria")
        @Size(max = 2000, message = "La descripcion de la incidencia no debe superar 2000 caracteres")
        String description,

        @NotNull(message = "La categoria de la incidencia es obligatoria")
        IncidentSeverity severity,

        @NotNull(message = "La prioridad de la incidencia es obligatoria")
        IncidentPriority priority,

        @Email(message = "El correo institucional no tiene un formato valido")
        @Size(max = 160, message = "El correo institucional no debe superar 160 caracteres")
        String institutionalEmail,

        IncidentReportKind reportKind
) {}
