package com.sigla.sigla_backend.inventory.application.equipment.command;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentStatus;

import java.util.UUID;

public record UpdateEquipmentStatusCommand(
        UUID id,
        EquipmentStatus status
) {}
