/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.ProductesMensualsDto;
import copernic.cat.easytraza.service.StatsService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST encargado de la obtención de estadísticas del sistema.
 *
 * <p>
 * Proporciona endpoints para consultar datos analíticos y métricas, como la
 * producción mensual de productos.</p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/stats</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/stats")
public class StatsController {
    private static final Logger logger =
            LoggerFactory.getLogger(StatsController.class);

    private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    /**
     * Obtiene el número de productos generados en un mes concreto.
     *
     * @param year año de la consulta
     * @param month mes de la consulta
     * @return lista de estadísticas de productos mensuales
     */
    @GetMapping("/productes-mensuals")
    public List<ProductesMensualsDto> getProductesMensuals(
            @RequestParam int year,
            @RequestParam int month
    ) {
         logger.info(
                "Estadísticas de productos mensuales obtenidas correctamente"
        );
        return statsService.getProductesMensuals(year, month);
    }
}
