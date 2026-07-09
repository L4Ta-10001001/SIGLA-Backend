package com.sigla.sigla_backend.inventory.infrastructure.in.web.installedsoftware;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateInstalledSoftwareRequest(

        @NotNull(message = "El equipo del software instalado es obligatorio")
        UUID equipmentId,

        @NotBlank(message = "El nombre del software instalado es obligatorio")
        @Size(max = 100, message = "El nombre del software instalado no debe superar 100 caracteres")
        String name,

        @NotBlank(message = "La version del software instalado es obligatoria")
        @Size(max = 50, message = "La version del software instalado no debe superar 50 caracteres")
        String version
) {}
