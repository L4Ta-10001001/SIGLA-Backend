package com.sigla.sigla_backend.laboratory.domain.valueobject;

public record LaboratoryName(String value) {

    public LaboratoryName {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("Laboratory name cannot be blank");
        if (value.length() > 100)
            throw new IllegalArgumentException("Laboratory name cannot exceed 100 characters");
    }
}