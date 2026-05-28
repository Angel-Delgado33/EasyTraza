/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.Lot;
import copernic.cat.easytraza.enums.EstatLot;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la entidad {@link Lot}.
 *
 * <p>
 * Permite realizar operaciones CRUD y consultas específicas sobre los lotes del
 * sistema.</p>
 */
public interface LotRepository extends JpaRepository<Lot, Long> {

    /**
     * Obtiene los lotes filtrados por materia prima y estado.
     *
     * @param materiaId identificador de la materia prima
     * @param estat estado del lote
     * @return lista de lotes que cumplen los filtros
     */
    List<Lot> findByMateriaPrimaIdAndEstat(Long materiaId, EstatLot estat);

    /**
     * Obtiene todos los lotes que tienen un determinado estado.
     *
     * @param estat estado del lote
     * @return lista de lotes con ese estado
     */
    List<Lot> findByEstat(EstatLot estat);
}
