package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.AlbaraClientDTO;
import copernic.cat.easytraza.dtos.LiniaProduccioDTO;
import copernic.cat.easytraza.entities.AlbaraClient;
import copernic.cat.easytraza.entities.LiniaProduccio;
import copernic.cat.easytraza.enums.EstatAlbaraClient;
import copernic.cat.easytraza.service.AlbaraClientService;
import copernic.cat.easytraza.service.LiniaProduccioService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST encargado de la gestión de albaranes de cliente y sus líneas
 * de producción.
 *
 * <p>
 * Permite realizar operaciones CRUD sobre {@link AlbaraClient} y
 * {@link LiniaProduccio}, así como cambiar el estado de los albaranes y
 * gestionar su entrega.</p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/albara-client</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/albara-client")
@CrossOrigin(origins = "*")
public class AlbaraClientController {

    private static final Logger logger
            = LoggerFactory.getLogger(AlbaraClientController.class);

    private final AlbaraClientService albaraService;
    private final LiniaProduccioService liniaService;

    public AlbaraClientController(
            AlbaraClientService albaraService,
            LiniaProduccioService liniaService
    ) {
        this.albaraService = albaraService;
        this.liniaService = liniaService;
    }

    // =========================
    // ALBARANES
    // =========================
    /**
     * Obtiene todos los albaranes de cliente.
     *
     * @return lista de albaranes existentes
     */
    @GetMapping
    public ResponseEntity<List<AlbaraClient>> findAll() {
        logger.info("Solicitud para obtener todos los albaranes de cliente");
        return ResponseEntity.ok(albaraService.findAll());
    }

    /**
     * Obtiene un albarán de cliente por su identificador.
     *
     * @param id identificador del albarán
     * @return albarán encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<AlbaraClient> findById(@PathVariable Long id) {
        logger.info("Solicitud para obtener albarán con id {}", id);
        return ResponseEntity.ok(albaraService.findById(id));
    }

    /**
     * Crea un nuevo albarán de cliente.
     *
     * @param dto datos del albarán a crear
     * @return albarán creado
     */
    @PostMapping
    public ResponseEntity<AlbaraClient> create(@RequestBody AlbaraClientDTO dto) {
        logger.info("Solicitud para crear un nuevo albarán de cliente");
        return ResponseEntity.ok(albaraService.create(dto));
    }

    /**
     * Actualiza un albarán de cliente existente.
     *
     * @param id identificador del albarán
     * @param dto nuevos datos del albarán
     * @return albarán actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<AlbaraClient> update(
            @PathVariable Long id,
            @RequestBody AlbaraClientDTO dto
    ) {
        logger.info("Albarán actualizado correctamente con id {}", id);
        return ResponseEntity.ok(albaraService.update(id, dto));
    }

    /**
     * Elimina un albarán de cliente por su id.
     *
     * @param id identificador del albarán a eliminar
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        albaraService.delete(id);
        logger.info("Albarán eliminado correctamente con id {}", id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Marca un albarán como entregado.
     *
     * @param id identificador del albarán
     * @return albarán actualizado con estado entregado
     */
    @PutMapping("/{id}/entregar")
    public ResponseEntity<AlbaraClient> entregar(@PathVariable Long id) {
        logger.info("Albarán entregado correctamente con id {}", id);
        return ResponseEntity.ok(albaraService.entregar(id));
    }

    /**
     * Cambia el estado de un albarán de cliente.
     *
     * @param id identificador del albarán
     * @param estat nuevo estado del albarán
     * @return albarán actualizado o mensaje de error si falla
     */
    @PutMapping("/{id}/estat")
    public ResponseEntity<?> cambiarEstat(
            @PathVariable Long id,
            @RequestParam EstatAlbaraClient estat
    ) {
        logger.info(
                "Solicitud para cambiar el estado del albarán {} a {}",
                id,
                estat);
        try {
            logger.info(
                    "Estado del albarán {} cambiado correctamente a {}",
                    id,
                    estat
            );
            return ResponseEntity.ok(albaraService.cambiarEstat(id, estat));
        } catch (RuntimeException e) {
            logger.error(
                    "Error al cambiar el estado del albarán {}: {}",
                    id,
                    e.getMessage()
            );
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // =========================
    // LINEAS PRODUCCIÓN
    // =========================
    /**
     * Obtiene todas las líneas de producción.
     *
     * @return lista de líneas de producción
     */
    @GetMapping("/linies")
    public ResponseEntity<List<LiniaProduccio>> getAllLinies() {

        logger.info("Solicitud para obtener todas las líneas de producción");
        return ResponseEntity.ok(liniaService.findAll());
    }

    /**
     * Obtiene una línea de producción por su identificador.
     *
     * @param id identificador de la línea de producción
     * @return línea de producción encontrada
     */
    @GetMapping("/linies/{id}")
    public ResponseEntity<LiniaProduccio> getLiniaById(@PathVariable Long id) {
        logger.info("Solicitud para obtener línea de producción con id {}", id);
        return ResponseEntity.ok(liniaService.findById(id));
    }

    /**
     * Crea una nueva línea de producción asociada a un albarán.
     *
     * @param albaraId identificador del albarán
     * @param dto datos de la línea de producción
     * @return línea creada
     */
    @PostMapping("/{albaraId}/linies")
    public ResponseEntity<LiniaProduccio> createLinia(
            @PathVariable Long albaraId,
            @RequestBody LiniaProduccioDTO dto
    ) {
        logger.info(
                "Línea de producción creada correctamente"
        );
        return ResponseEntity.ok(liniaService.create(albaraId, dto));
    }

    /**
     * Elimina una línea de producción por su id.
     *
     * @param id identificador de la línea de producción
     */
    @DeleteMapping("/linies/{id}")
    public ResponseEntity<Void> deleteLinia(@PathVariable Long id) {
        liniaService.delete(id);
        logger.info(
                "Línea de producción eliminada correctamente con id {}",
                id
        );
        return ResponseEntity.noContent().build();
    }

    /**
     * Obtiene las líneas de producción asociadas a un lote.
     *
     * @param lotId identificador del lote
     * @return lista de líneas de producción del lote
     */
    @GetMapping("/linies/lot/{lotId}")
    public ResponseEntity<List<LiniaProduccio>> getLiniesByLot(
            @PathVariable Long lotId
    ) {
        logger.info(
                "Solicitud para obtener líneas de producción del lote {}",
                lotId
        );
        return ResponseEntity.ok(
                liniaService.findByLot(lotId)
        );
    }
}
