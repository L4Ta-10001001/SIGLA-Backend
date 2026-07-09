package com.sigla.sigla_backend.academic.application.subject.command;

import java.util.UUID;

public record UpdateSubjectCommand(
        UUID id,
        UUID academicProgramId,
        String name,
        Integer semester) {
}
