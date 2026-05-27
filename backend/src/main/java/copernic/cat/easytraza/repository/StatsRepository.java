/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.dtos.ProductesMensualsDto;
import copernic.cat.easytraza.entities.AlbaraClient;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Repositorio especializado en estadísticas del sistema.
 *
 * <p>
 * Extiende {@link JpaRepository} sobre {@link AlbaraClient} para obtener
 * consultas analíticas relacionadas con producción y entregas.</p>
 */
public interface StatsRepository extends JpaRepository<AlbaraClient, Long> {

    /**
     * Obtiene la cantidad total de productos entregados por día en un mes y año
     * concretos.
     *
     * <p>
     * Solo se tienen en cuenta los albaranes con estado {@code LLIURAT}.</p>
     *
     * @param year año de consulta
     * @param month mes de consulta
     * @return lista de resultados diarios agregados
     */
    @Query("""
    SELECT new copernic.cat.easytraza.dtos.ProductesMensualsDto(
        DAY(a.dataEntrega),
        SUM(l.quantitat)
    )
    FROM AlbaraClient a
    JOIN a.linies l
    WHERE YEAR(a.dataEntrega) = :year
    AND MONTH(a.dataEntrega) = :month
    AND a.estat = copernic.cat.easytraza.enums.EstatAlbaraClient.LLIURAT
    GROUP BY DAY(a.dataEntrega)
    ORDER BY DAY(a.dataEntrega)
""")
    List<ProductesMensualsDto> getProductesMensuals(
            @Param("year") int year,
            @Param("month") int month
    );
}
