package com.sigla.sigla_backend.auth.infrastructure.out.security;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.Map;
import java.util.UUID;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sigla.sigla_backend.auth.application.auth.port.JwtTokenIssuer;
import com.sigla.sigla_backend.auth.domain.model.User;

@Component
public class JwtTokenService implements JwtTokenIssuer {

    private static final String HMAC_ALGORITHM = "HmacSHA256";

    private final ObjectMapper objectMapper;
    private final String secret;
    private final long expirationSeconds;

    public JwtTokenService(
            ObjectMapper objectMapper,
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration-seconds:86400}") long expirationSeconds) {
        this.objectMapper = objectMapper;
        this.secret = secret;
        this.expirationSeconds = expirationSeconds;
    }

    @Override
    public String issue(User user) {
        var now = Instant.now().getEpochSecond();
        var header = Map.of("alg", "HS256", "typ", "JWT");
        var payload = Map.of(
                "sub", user.id().value().toString(),
                "email", user.email().value(),
                "role", user.role().name(),
                "iat", now,
                "exp", now + expirationSeconds);

        var unsignedToken = base64Json(header) + "." + base64Json(payload);
        return unsignedToken + "." + sign(unsignedToken);
    }

    public boolean isValid(String token) {
        try {
            var parts = token.split("\\.");
            if (parts.length != 3) {
                return false;
            }

            var unsignedToken = parts[0] + "." + parts[1];
            if (!sign(unsignedToken).equals(parts[2])) {
                return false;
            }

            return getExpiration(token) > Instant.now().getEpochSecond();
        } catch (RuntimeException exception) {
            return false;
        }
    }

    public UUID getUserId(String token) {
        return UUID.fromString(payload(token).get("sub").toString());
    }

    private long getExpiration(String token) {
        return Long.parseLong(payload(token).get("exp").toString());
    }

    private Map<String, Object> payload(String token) {
        try {
            var payloadJson = new String(Base64.getUrlDecoder().decode(token.split("\\.")[1]), StandardCharsets.UTF_8);
            return objectMapper.readValue(payloadJson, new TypeReference<>() {});
        } catch (Exception exception) {
            throw new IllegalArgumentException("El token JWT no es valido", exception);
        }
    }

    private String base64Json(Map<String, ?> value) {
        try {
            return Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(objectMapper.writeValueAsBytes(value));
        } catch (Exception exception) {
            throw new IllegalStateException("No se pudo generar el token JWT", exception);
        }
    }

    private String sign(String value) {
        try {
            var mac = Mac.getInstance(HMAC_ALGORITHM);
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), HMAC_ALGORITHM));
            return Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(mac.doFinal(value.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception exception) {
            throw new IllegalStateException("No se pudo firmar el token JWT", exception);
        }
    }
}
