package com.sigla.sigla_backend.dashboard.infrastructure.in.web;

import com.sigla.sigla_backend.incident.domain.model.IncidentPriority;
import com.sigla.sigla_backend.incident.domain.model.IncidentReportKind;
import com.sigla.sigla_backend.incident.domain.model.IncidentSeverity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record PublicCreateIncidentRequest(

        @NotNull(message = "El laboratorio del reporte es obligatorio")
        UUID laboratoryId,

        UUID equipmentId,

        UUID workstationId,

        @NotNull(message = "El tipo del reporte es obligatorio")
        UUID typeId,

        @NotBlank(message = "La descripcion del reporte es obligatoria")
        @Size(max = 2000, message = "La descripcion del reporte no debe superar 2000 caracteres")
        String description,

        @NotNull(message = "La categoria del reporte es obligatoria")
        IncidentSeverity severity,

        @NotNull(message = "La prioridad del reporte es obligatoria")
        IncidentPriority priority,

        @NotBlank(message = "El correo institucional es obligatorio")
        @Email(message = "El correo institucional no tiene un formato valido")
        @Size(max = 160, message = "El correo institucional no debe superar 160 caracteres")
        String institutionalEmail,

        @NotNull(message = "El tipo de reporte es obligatorio")
        IncidentReportKind reportKind
) {
}
