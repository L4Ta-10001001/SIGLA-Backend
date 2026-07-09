package com.sigla.sigla_backend.laboratory.domain.valueobject;

public record LaboratoryName(String value) {

    public LaboratoryName {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("El nombre del laboratorio es obligatorio");
        if (value.length() > 100)
            throw new IllegalArgumentException("El nombre del laboratorio no debe superar 100 caracteres");
    }
}
