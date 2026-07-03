package com.sigla.sigla_backend.scheduling.domain.service;

import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;

public interface SubjectChecker {

    boolean existsSubject(SubjectId subjectId);
}
