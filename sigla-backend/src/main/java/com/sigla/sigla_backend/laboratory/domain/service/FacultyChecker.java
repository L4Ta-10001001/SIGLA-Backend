package com.sigla.sigla_backend.laboratory.domain.service;

import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;

public interface FacultyChecker {

    boolean existsFaculty(FacultyId facultyId);
}
