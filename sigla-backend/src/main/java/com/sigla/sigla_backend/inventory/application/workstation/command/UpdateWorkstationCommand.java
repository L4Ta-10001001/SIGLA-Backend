package com.sigla.sigla_backend.inventory.application.workstation.command;

import java.util.UUID;

public record UpdateWorkstationCommand(
        UUID id,
        UUID laboratoryId,
        String code,
        int rowNumber,
        int columnNumber
) {}
