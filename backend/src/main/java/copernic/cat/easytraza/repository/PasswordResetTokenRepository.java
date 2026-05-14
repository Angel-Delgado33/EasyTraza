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
 *
 * @author angel
 */
public interface PasswordResetTokenRepository
        extends JpaRepository<PasswordResetToken, Long> {

    Optional<PasswordResetToken> findByToken(String token);

    @Modifying
    @Transactional
    void deleteByUserId(Long userId);

    Optional<PasswordResetToken> findByUserId(Long userId);

}
