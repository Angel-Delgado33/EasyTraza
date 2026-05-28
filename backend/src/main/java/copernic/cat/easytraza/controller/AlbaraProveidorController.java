package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.AlbaraProveidorDto;
import copernic.cat.easytraza.service.AlbaraProveidorService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST encargado de la gestión de albaranes de proveedor.
 *
 * <p>Permite crear, listar, consultar, actualizar y eliminar albaranes
 * de proveedores dentro del sistema.</p>
 *
 * <p>Base URL: <code>/api/albaranes</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/albaranes")
public class AlbaraProveidorController {
     private static final Logger logger =
            LoggerFactory.getLogger(AlbaraProveidorController.class);

    @Autowired
    private AlbaraProveidorService albaraService;

    /**
     * Crea un nuevo albarán de proveedor.
     *
     * @param dto datos del albarán a crear
     */
    @PostMapping
    public void crearAlbara(@RequestBody AlbaraProveidorDto dto) {
         logger.info("Solicitud para crear un nuevo albarán de proveedor");
        albaraService.crearAlbara(dto);
        logger.info("Albarán de proveedor creado correctamente");
    }

    /**
     * Obtiene el listado de todos los albaranes de proveedor.
     *
     * @return lista de albaranes
     */
    @GetMapping
    public List<?> listar() {
         logger.info("Solicitud para obtener todos los albaranes de proveedor");
        return albaraService.findAll();
    }

    /**
     * Obtiene un albarán de proveedor por su identificador.
     *
     * @param id identificador del albarán
     * @return albarán encontrado
     */
    @GetMapping("/{id}")
    public AlbaraProveidorDto getById(@PathVariable Long id) {
         logger.info(
                "Solicitud para obtener albarán de proveedor con id {}",
                id
        );
        return albaraService.findById(id);
    }

    /**
     * Elimina un albarán de proveedor por su id.
     *
     * @param id identificador del albarán
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        logger.warn(
                "Solicitud para eliminar albarán de proveedor con id {}",
                id
        );
        albaraService.delete(id);
         logger.info(
                "Albarán de proveedor eliminado correctamente con id {}",
                id
        );
    }

    /**
     * Actualiza un albarán de proveedor existente.
     *
     * @param id identificador del albarán
     * @param dto nuevos datos del albarán
     */
    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody AlbaraProveidorDto dto) {
         logger.info(
                "Solicitud para actualizar albarán de proveedor con id {}",
                id
        );
        albaraService.update(id, dto);
         logger.info(
                "Albarán de proveedor actualizado correctamente con id {}",
                id
        );
    }
}