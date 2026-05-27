/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import copernic.cat.easytraza.entities.PasswordResetToken;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;

/**
 * Repositorio JPA para la entidad {@link PasswordResetToken}.
 *
 * <p>
 * Gestiona los tokens de recuperación de contraseña asociados a usuarios,
 * incluyendo búsqueda y eliminación de tokens.</p>
 */
public interface PasswordResetTokenRepository
        extends JpaRepository<PasswordResetToken, Long> {

    /**
     * Busca un token de recuperación por su valor.
     *
     * @param token valor único del token
     * @return token encontrado si existe
     */
    Optional<PasswordResetToken> findByToken(String token);

    /**
     * Elimina el token de recuperación asociado a un usuario.
     *
     * @param userId identificador del usuario
     */
    @Modifying
    @Transactional
    void deleteByUserId(Long userId);

    /**
     * Busca el token de recuperación asociado a un usuario.
     *
     * @param userId identificador del usuario
     * @return token encontrado si existe
     */
    Optional<PasswordResetToken> findByUserId(Long userId);

}
