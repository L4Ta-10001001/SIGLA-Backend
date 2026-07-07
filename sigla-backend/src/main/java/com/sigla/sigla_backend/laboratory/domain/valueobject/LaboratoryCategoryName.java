package com.sigla.sigla_backend.laboratory.domain.valueobject;

import java.util.Objects;

public record LaboratoryCategoryName(String value) {

    public LaboratoryCategoryName {
        value = Objects.requireNonNull(value, "El nombre de la categoria de laboratorio es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoria de laboratorio es obligatorio");
        }
        if (value.length() > 100) {
            throw new IllegalArgumentException("El nombre de la categoria de laboratorio no debe superar 100 caracteres");
        }
    }
}
