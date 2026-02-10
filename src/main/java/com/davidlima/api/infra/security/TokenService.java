package com.davidlima.api.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.davidlima.api.domain.usuario.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TokenService {

  @Value("${api.security.token.secret}")
  private String secret;

  public String generarToken(Usuario usuario) {
    try {
      var algoritmo = Algorithm.HMAC256(secret);
      return JWT.create()
              .withIssuer("API voll.med")
              .withSubject(usuario.getLogin())
              .withExpiresAt(fechaExpiracion())
              .sign(algoritmo);
    } catch (
            JWTCreationException exception){
      throw new RuntimeException("Error al generar el token JWT", exception);
    }
  }

  private Instant fechaExpiracion() {
    return Instant.now().plusSeconds(2 * 60 * 60); // 2 horas
  }

  public String getSubject(String tokenJWT) {
    try {
      var algoritmo = Algorithm.HMAC256(secret);
      return JWT.require(algoritmo)
              // specify any specific claim validations
              .withIssuer("API voll.med")
              // reusable verifier instance
              .build()
              .verify(tokenJWT)
              .getSubject();

    } catch (JWTVerificationException exception) {
      throw new RuntimeException("Token JWT inválido o expirado");
    }
  }
}
