/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.ProductoFinal;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la entidad {@link ProductoFinal}.
 *
 * <p>
 * Permite realizar operaciones CRUD y búsquedas sobre productos finales.</p>
 */
public interface ProductoFinalRepository extends JpaRepository<ProductoFinal, Long> {

    /**
     * Busca un producto final por su nombre exacto.
     *
     * @param nombre nombre del producto final
     * @return producto encontrado si existe
     */
    Optional<ProductoFinal> findByNombre(String nombre);
}
