/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.Proveidor;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la entidad {@link Proveidor}.
 *
 * <p>
 * Permite realizar operaciones CRUD y búsquedas sobre proveedores.</p>
 */
public interface ProveidorRepository extends JpaRepository<Proveidor, Long> {

    /**
     * Busca un proveedor cuyo nombre contenga el texto indicado, ignorando
     * mayúsculas y minúsculas.
     *
     * @param nombre texto parcial del nombre del proveedor
     * @return proveedor encontrado si existe
     */
    Optional<Proveidor> findByNombreIgnoreCaseContaining(String nombre);
}
