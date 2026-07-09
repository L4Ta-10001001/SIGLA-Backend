package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.Objects;

public record InstalledSoftwareName(String value) {

    public InstalledSoftwareName {
        value = Objects.requireNonNull(value, "El nombre del software instalado es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre del software instalado es obligatorio");
        }
        if (value.length() > 100) {
            throw new IllegalArgumentException("El nombre del software instalado no debe superar 100 caracteres");
        }
    }
}
