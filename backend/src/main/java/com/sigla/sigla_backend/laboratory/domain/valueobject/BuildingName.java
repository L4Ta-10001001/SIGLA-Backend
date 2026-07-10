package com.sigla.sigla_backend.laboratory.domain.valueobject;

import java.util.Objects;

public record BuildingName(String value) {

    public BuildingName {
        value = Objects.requireNonNull(value, "El nombre del edificio es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre del edificio es obligatorio");
        }
        if (value.length() > 100) {
            throw new IllegalArgumentException("El nombre del edificio no debe superar 100 caracteres");
        }
    }
}
