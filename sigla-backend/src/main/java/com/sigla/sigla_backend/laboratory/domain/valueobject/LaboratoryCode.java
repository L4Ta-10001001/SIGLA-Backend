package com.sigla.sigla_backend.laboratory.domain.valueobject;

public record LaboratoryCode(String value) {

    public LaboratoryCode {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("Laboratory code cannot be blank");
        if (value.length() > 20)
            throw new IllegalArgumentException("Laboratory code cannot exceed 20 characters");
    }
}