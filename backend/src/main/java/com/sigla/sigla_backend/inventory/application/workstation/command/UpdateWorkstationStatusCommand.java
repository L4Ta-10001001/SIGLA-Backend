package com.sigla.sigla_backend.inventory.application.workstation.command;

import com.sigla.sigla_backend.inventory.domain.model.WorkstationStatus;

import java.util.UUID;

public record UpdateWorkstationStatusCommand(
        UUID id,
        WorkstationStatus status
) {}
