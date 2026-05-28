/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.Usuari;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la entidad {@link Usuari}.
 *
 * <p>
 * Permite realizar operaciones CRUD y búsquedas sobre usuarios del sistema.</p>
 */
public interface UsuariRepository extends JpaRepository<Usuari, Long> {

    /**
     * Busca un usuario por su correo electrónico.
     *
     * @param email correo electrónico del usuario
     * @return usuario encontrado si existe
     */
    Optional<Usuari> findByEmail(String email);
}
