package com.sigla.sigla_backend.laboratory.domain.valueobject;

public record LaboratoryCode(String value) {

    public LaboratoryCode {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("El codigo del laboratorio es obligatorio");
        if (value.length() > 20)
            throw new IllegalArgumentException("El codigo del laboratorio no debe superar 20 caracteres");
    }
}
