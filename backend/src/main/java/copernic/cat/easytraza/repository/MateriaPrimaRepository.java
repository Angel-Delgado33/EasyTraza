/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.MateriaPrima;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la entidad {@link MateriaPrima}.
 *
 * <p>
 * Permite realizar operaciones CRUD y búsquedas sobre materias primas.</p>
 */
public interface MateriaPrimaRepository extends JpaRepository<MateriaPrima, Long> {

    /**
     * Busca una materia prima por su nombre exacto.
     *
     * @param nombre nombre de la materia prima
     * @return materia prima encontrada si existe
     */
    Optional<MateriaPrima> findByNombre(String nombre);

    /**
     * Busca una materia prima por coincidencia parcial de nombre, ignorando
     * mayúsculas y minúsculas. Usado principalmente en OCR.
     *
     * @param nombre texto parcial del nombre
     * @return materia prima encontrada si existe
     */
    Optional<MateriaPrima> findByNombreIgnoreCaseContaining(String nombre);
}
