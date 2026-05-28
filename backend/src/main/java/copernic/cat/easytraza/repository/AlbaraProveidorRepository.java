/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.AlbaraProveidor;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la entidad {@link AlbaraProveidor}.
 *
 * <p>Permite realizar operaciones CRUD sobre los albaranes de proveedor
 * sin necesidad de implementación manual.</p>
 */
public interface AlbaraProveidorRepository extends JpaRepository<AlbaraProveidor, Long> {
}
