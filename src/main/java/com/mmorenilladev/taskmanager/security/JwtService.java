package com.mmorenilladev.taskmanager.security;

import java.time.Instant;
import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

/**
 * 
 * Servicio para flujo JWT
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Service
public class JwtService {

    private final SecretKey key;
    private final long expiration;

    /**
     * Constructor del servicio JWT
     * 
     * @param secret     La clave secreta para firmar los tokens
     * @param expiration El tiempo de expiración del token en milisegundos
     */
    public JwtService(@Value("${jwt.secret}") String secret, @Value("${jwt.expiration}") long expiration) {
        this.expiration = expiration;
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    /**
     * Genera un token JWT para el usuario dado
     * 
     * @param user El usuario para el cual generar el token
     * @return El token JWT generado
     */
    public String generateToken(UserDetails user) {
        // Lógica para generar el token JWT

        long now = System.currentTimeMillis();

        return Jwts.builder()
                .subject(user.getUsername())
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.ofEpochMilli(now + expiration)))
                .signWith(key)
                .compact();
    }

    /**
     * Extrae un claim específico de un token JWT
     * 
     * @param token    El token JWT del cual extraer el claim
     * @param resolver La función para resolver el claim
     * @return El claim extraído
     */
    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return resolver.apply(claims);
    }

    /**
     * Extrae el nombre de usuario de un token JWT
     * 
     * @param token El token JWT del cual extraer el nombre de usuario
     * @return El nombre de usuario extraído
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Verifica si un token JWT es válido para el usuario dado
     * 
     * @param token El token JWT a verificar
     * @param user  El usuario para el cual verificar el token
     * @return true si el token es válido, false en caso contrario
     */
    public boolean isTokenValid(String token, UserDetails user) {
        try {
            return extractUsername(token).equals(user.getUsername());
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}