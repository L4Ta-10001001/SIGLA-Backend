package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.Objects;

public record WorkstationCode(String value) {

    public WorkstationCode {
        value = Objects.requireNonNull(value, "El codigo del puesto de trabajo es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El codigo del puesto de trabajo es obligatorio");
        }
        if (value.length() > 30) {
            throw new IllegalArgumentException("El codigo del puesto de trabajo no debe superar 30 caracteres");
        }
    }
}
