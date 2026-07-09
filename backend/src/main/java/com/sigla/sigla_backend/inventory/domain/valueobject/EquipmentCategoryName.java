package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.Objects;

public record EquipmentCategoryName(String value) {

    public EquipmentCategoryName {
        value = Objects.requireNonNull(value, "El nombre de la categoria de equipo es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoria de equipo es obligatorio");
        }
        if (value.length() > 100) {
            throw new IllegalArgumentException("El nombre de la categoria de equipo no debe superar 100 caracteres");
        }
    }
}
