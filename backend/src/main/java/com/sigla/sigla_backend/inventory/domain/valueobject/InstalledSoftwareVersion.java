package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.Objects;

public record InstalledSoftwareVersion(String value) {

    public InstalledSoftwareVersion {
        value = Objects.requireNonNull(value, "La version del software instalado es obligatoria").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("La version del software instalado es obligatoria");
        }
        if (value.length() > 50) {
            throw new IllegalArgumentException("La version del software instalado no debe superar 50 caracteres");
        }
    }
}
