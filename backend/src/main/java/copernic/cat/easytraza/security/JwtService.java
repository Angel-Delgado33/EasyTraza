/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;

/**
 * Servicio encargado de la creación, firma y validación de tokens JWT.
 *
 * <p>
 * Utiliza la librería {@code io.jsonwebtoken (JJWT)} para generar tokens
 * firmados con clave secreta y para extraer información (claims) desde los
 * mismos.</p>
 *
 * <p>
 * Este servicio se usa principalmente para:
 * <ul>
 * <li>Generar tokens tras el login</li>
 * <li>Extraer información del usuario (email, rol)</li>
 * <li>Validar la autenticidad y expiración del token</li>
 * </ul>
 * </p>
 *
 * <p>
 * El secreto JWT se obtiene desde la propiedad {@code jwt.secret} del archivo
 * de configuración.</p>
 *
 * @author angel
 */
@Service
public class JwtService {
       private static final Logger logger =
            LoggerFactory.getLogger(JwtService.class);

    @Value("${jwt.secret}")
    private String secret;

    /**
     * Obtiene la clave de firma HMAC a partir del secreto configurado.
     *
     * @return clave utilizada para firmar y verificar tokens JWT
     */
    private Key getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    /**
     * Genera un token JWT para un usuario autenticado.
     *
     * @param email correo electrónico del usuario (subject del token)
     * @param rol rol del usuario (claim adicional)
     * @return token JWT firmado con expiración de 1 hora
     */
    public String generateToken(String email, String rol) {
         logger.info("Generando token JWT para {}", email);
        return Jwts.builder()
                .setSubject(email)
                .addClaims(Map.of("rol", rol))
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1h
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
        
    }

    /**
     * Extrae el email (subject) del token JWT.
     *
     * @param token token JWT
     * @return email del usuario
     */
    public String extractEmail(String token) {
          logger.debug("Extrayendo email desde token JWT");
        return extractAllClaims(token).getSubject();
    }

    /**
     * Extrae el rol del usuario desde el token JWT.
     *
     * @param token token JWT
     * @return rol almacenado en los claims
     */
    public String extractRol(String token) {
          logger.debug("Extrayendo rol desde token JWT");
        return extractAllClaims(token).get("rol", String.class);
    }

    /**
     * Parsea el token JWT y devuelve todos sus claims.
     *
     * @param token token JWT
     * @return claims del token
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Comprueba si un token JWT ha expirado.
     *
     * @param token token JWT
     * @return true si el token está expirado, false en caso contrario
     */
    public boolean isTokenExpired(String token) {
        logger.warn("Token JWT expirado");
        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());
    }

    /**
     * Valida completamente un token JWT comparando su email y comprobando
     * expiración.
     *
     * @param token token JWT
     * @param email email esperado del usuario
     * @return true si el token es válido, false si es inválido o está expirado
     */
    public boolean isTokenValid(String token, String email) {
        try {
            return extractEmail(token).equals(email) && !isTokenExpired(token);
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
