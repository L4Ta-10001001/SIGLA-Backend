package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.Objects;

public record EquipmentName(String value) {

    public EquipmentName {
        value = Objects.requireNonNull(value, "El nombre del equipo es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo es obligatorio");
        }
        if (value.length() > 100) {
            throw new IllegalArgumentException("El nombre del equipo no debe superar 100 caracteres");
        }
    }
}
