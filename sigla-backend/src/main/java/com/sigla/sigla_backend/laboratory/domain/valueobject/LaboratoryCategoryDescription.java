package com.sigla.sigla_backend.laboratory.domain.valueobject;

import java.util.Objects;

public record LaboratoryCategoryDescription(String value) {

    public LaboratoryCategoryDescription {
        value = Objects.requireNonNull(value, "La descripcion de la categoria de laboratorio es obligatoria").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("La descripcion de la categoria de laboratorio es obligatoria");
        }
        if (value.length() > 255) {
            throw new IllegalArgumentException("La descripcion de la categoria de laboratorio no debe superar 255 caracteres");
        }
    }
}
