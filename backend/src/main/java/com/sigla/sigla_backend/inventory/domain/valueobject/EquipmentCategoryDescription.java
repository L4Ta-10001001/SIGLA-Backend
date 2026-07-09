package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.Objects;

public record EquipmentCategoryDescription(String value) {

    public EquipmentCategoryDescription {
        value = Objects.requireNonNull(value, "La descripcion de la categoria de equipo es obligatoria").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("La descripcion de la categoria de equipo es obligatoria");
        }
        if (value.length() > 255) {
            throw new IllegalArgumentException("La descripcion de la categoria de equipo no debe superar 255 caracteres");
        }
    }
}
