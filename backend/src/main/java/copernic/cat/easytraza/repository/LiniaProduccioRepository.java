/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.LiniaProduccio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la entidad {@link LiniaProduccio}.
 *
 * <p>Permite realizar operaciones CRUD sobre las líneas de producción
 * dentro del sistema.</p>
 */
@Repository
public interface LiniaProduccioRepository extends JpaRepository<LiniaProduccio, Long> {
}
