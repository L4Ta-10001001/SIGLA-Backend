package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.UUID;

public record InstalledSoftwareId(UUID value) {

    public InstalledSoftwareId {
        if (value == null) {
            throw new IllegalArgumentException("El identificador del software instalado es obligatorio");
        }
    }

    public static InstalledSoftwareId generate() {
        return new InstalledSoftwareId(UUID.randomUUID());
    }

    public static InstalledSoftwareId of(UUID value) {
        return new InstalledSoftwareId(value);
    }
}
