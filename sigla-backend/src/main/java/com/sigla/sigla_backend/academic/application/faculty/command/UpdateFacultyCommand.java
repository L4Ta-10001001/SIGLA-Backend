package com.sigla.sigla_backend.academic.application.faculty.command;

import java.util.UUID;

public record UpdateFacultyCommand(UUID id, String name) {
}
