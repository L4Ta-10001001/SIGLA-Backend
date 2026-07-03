package com.sigla.sigla_backend.scheduling.domain.exception;

import java.util.UUID;

public class BaseScheduleDoesNotBelongToAcademicPeriodException extends RuntimeException {

    public BaseScheduleDoesNotBelongToAcademicPeriodException(UUID baseScheduleId, UUID academicPeriodId) {
        super("El horario base " + baseScheduleId + " no pertenece al periodo academico " + academicPeriodId);
    }
}
