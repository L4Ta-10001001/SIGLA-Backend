package com.sigla.sigla_backend.academic.application.program.command;

import java.util.UUID;

public record UpdateAcademicProgramCommand(UUID id, UUID facultyId, String name) {
}
