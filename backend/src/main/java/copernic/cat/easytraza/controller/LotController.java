/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.LotListDto;
import copernic.cat.easytraza.entities.LiniaProduccio;
import copernic.cat.easytraza.entities.Lot;
import copernic.cat.easytraza.enums.EstatLot;
import copernic.cat.easytraza.repository.LotRepository;
import copernic.cat.easytraza.service.LiniaProduccioService;
import copernic.cat.easytraza.service.LotService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST encargado de la gestión de lotes.
 *
 * <p>
 * Permite consultar listados de lotes, filtrar por línea de producción y
 * cambiar el estado de los lotes.</p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/lots</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/lots")
public class LotController {

    private static final Logger logger
            = LoggerFactory.getLogger(LotController.class);

    @Autowired
    private LotService lotService;

    @Autowired
    private LiniaProduccioService liniaService;

    /**
     * Obtiene el listado de todos los lotes.
     *
     * @return lista de lotes en formato DTO
     */
    @GetMapping
    public List<LotListDto> listarLots() {
        logger.info("Solicitud para obtener todos los lotes");
        return lotService.findAll();
    }

    /**
     * Cambia el estado de un lote.
     *
     * @param id identificador del lote
     * @param estat nuevo estado del lote
     * @param forzar indica si se fuerza el cambio de estado
     * @return lote actualizado o resultado de la operación
     */
    @PatchMapping("/{id}/estat")
    public ResponseEntity<?> canviarEstat(
            @PathVariable Long id,
            @RequestParam EstatLot estat,
            @RequestParam(defaultValue = "false") boolean forzar) {

        logger.info("Estado del lote {} cambiado correctamente", id);
        return ResponseEntity.ok(
                lotService.cambiarEstado(id, estat, forzar)
        );
    }

    /**
     * Obtiene los lotes asociados a una línea de producción.
     *
     * @param liniaId identificador de la línea de producción
     * @return lista de lotes asociados
     */
    @GetMapping("/linia/{liniaId}")
    public ResponseEntity<List<LotListDto>> getByLinia(
            @PathVariable Long liniaId
    ) {
        logger.info(
                "Solicitud para obtener lotes de la línea {}",
                liniaId
        );
        return ResponseEntity.ok(
                lotService.findByLinia(liniaId)
        );
    }
}
