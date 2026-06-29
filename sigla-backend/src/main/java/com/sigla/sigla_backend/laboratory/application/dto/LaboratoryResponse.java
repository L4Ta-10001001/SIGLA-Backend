package com.sigla.sigla_backend.laboratory.application.dto;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;

import java.time.LocalDateTime;
import java.util.UUID;

public record LaboratoryResponse(
        UUID id,
        String code,
        String name,
        LaboratoryType type,
        int capacity,
        LaboratoryStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}