package com.nutech.renaldyhidayatt.simsppob.security;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JwtProvider {
    static final String issuer = "SIMSPPOB";

    @Value("${springjwt.app.jwtSecret}")
    private String jwtSecret;

    @Value("${springjwt.app.jwtExpirationMs}")
    private Integer jwtExpirationMs;

    private JWTVerifier jwtVerifier;
    private final Algorithm algorithm;

    public JwtProvider(
            @Value("${springjwt.app.jwtSecret}") String jwtSecret,
            @Value("${springjwt.app.jwtExpirationMs}") int jwtExpirationMinutes) {
        this.jwtExpirationMs = jwtExpirationMinutes * 60 * 1000;
        this.algorithm = Algorithm.HMAC512(jwtSecret);
        this.jwtVerifier = JWT.require(algorithm).withIssuer(issuer).build();
    }

    public String generateToken(String email) {
        return JWT.create()
                .withIssuer(issuer)
                .withSubject(email)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .sign(algorithm);
    }

    public boolean validateToken(String token) {
        return decodeToken(token, jwtVerifier).isPresent();
    }

    public String getEmailFromToken(String token) {
        return decodeToken(token, jwtVerifier).get().getSubject();
    }

    private Optional<DecodedJWT> decodeToken(String token, JWTVerifier verifier) {
        try {
            return Optional.of(verifier.verify(token));
        } catch (JWTVerificationException e) {
            log.error("❌ Invalid token: {}", e.getMessage());
            return Optional.empty();
        }
    }

    public int getJwtExpirationMs() {
        return jwtExpirationMs;
    }
}
