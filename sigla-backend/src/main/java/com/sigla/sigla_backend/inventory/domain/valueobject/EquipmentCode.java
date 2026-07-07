package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.Objects;

public record EquipmentCode(String value) {

    public EquipmentCode {
        value = Objects.requireNonNull(value, "El codigo del equipo es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El codigo del equipo es obligatorio");
        }
        if (value.length() > 30) {
            throw new IllegalArgumentException("El codigo del equipo no debe superar 30 caracteres");
        }
    }
}
