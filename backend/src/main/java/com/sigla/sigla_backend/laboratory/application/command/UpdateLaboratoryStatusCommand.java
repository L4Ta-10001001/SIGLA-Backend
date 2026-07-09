package com.sigla.sigla_backend.laboratory.application.command;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import java.util.UUID;

public record UpdateLaboratoryStatusCommand(
        UUID id,
        LaboratoryStatus status
) {}