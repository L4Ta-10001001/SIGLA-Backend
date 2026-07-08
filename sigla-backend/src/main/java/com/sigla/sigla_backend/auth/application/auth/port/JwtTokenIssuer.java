package com.sigla.sigla_backend.auth.application.auth.port;

import com.sigla.sigla_backend.auth.domain.model.User;

public interface JwtTokenIssuer {

    String issue(User user);
}
