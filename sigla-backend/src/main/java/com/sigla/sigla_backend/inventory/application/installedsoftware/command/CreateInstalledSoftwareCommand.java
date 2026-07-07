package com.sigla.sigla_backend.inventory.application.installedsoftware.command;

import java.util.UUID;

public record CreateInstalledSoftwareCommand(
        UUID equipmentId,
        String name,
        String version
) {}
