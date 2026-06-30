package com.sigla.sigla_backend.academic.application.subject.command;

import java.util.UUID;

public record CreateSubjectCommand(
        UUID academicProgramId,
        String name,
        Integer semester) {
}
