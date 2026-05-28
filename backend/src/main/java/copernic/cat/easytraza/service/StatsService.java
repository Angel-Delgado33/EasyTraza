/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.ProductesMensualsDto;
import copernic.cat.easytraza.repository.StatsRepository;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la obtención de estadísticas del sistema.
 *
 * <p>
 * Proporciona acceso a consultas analíticas relacionadas con la producción,
 * delegando la obtención de datos al {@link StatsRepository}.</p>
 *
 * <p>
 * Actualmente incluye estadísticas de productos mensuales.</p>
 *
 * @author angel
 */
@Service
public class StatsService {
     private static final Logger log 
             = LoggerFactory.getLogger(StatsService.class);

    private final StatsRepository statsRepository;

    /**
     * Constructor del servicio.
     *
     * @param statsRepository repositorio encargado de consultas estadísticas
     */
    public StatsService(StatsRepository statsRepository) {
        
        this.statsRepository = statsRepository;
    }

    /**
     * Obtiene el número de productos producidos en un mes y año concretos.
     *
     * <p>
     * Este método delega la consulta al repositorio de estadísticas.</p>
     *
     * @param year año de consulta
     * @param month mes de consulta (1-12)
     * @return lista de {@link ProductesMensualsDto} con los resultados
     * agrupados
     */
    public List<ProductesMensualsDto> getProductesMensuals(int year, int month) {
           log.info("Consulta estadísticas productos mensuales iniciada. year={}, month={}", year, month);

        return statsRepository.getProductesMensuals(year, month);
    }
}
