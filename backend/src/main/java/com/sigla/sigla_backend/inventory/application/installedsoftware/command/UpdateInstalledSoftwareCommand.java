package com.sigla.sigla_backend.inventory.application.installedsoftware.command;

import java.util.UUID;

public record UpdateInstalledSoftwareCommand(
        UUID id,
        UUID equipmentId,
        String name,
        String version
) {}
