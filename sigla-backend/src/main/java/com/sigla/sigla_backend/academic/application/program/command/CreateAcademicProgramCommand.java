package com.sigla.sigla_backend.academic.application.program.command;

import java.util.UUID;

public record CreateAcademicProgramCommand(UUID facultyId, String name) {
}
