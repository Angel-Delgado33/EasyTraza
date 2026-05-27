package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.AlbaraProveidorDto;
import copernic.cat.easytraza.service.AlbaraProveidorService;
import java.util.List;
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

    @Autowired
    private AlbaraProveidorService albaraService;

    /**
     * Crea un nuevo albarán de proveedor.
     *
     * @param dto datos del albarán a crear
     */
    @PostMapping
    public void crearAlbara(@RequestBody AlbaraProveidorDto dto) {
        albaraService.crearAlbara(dto);
    }

    /**
     * Obtiene el listado de todos los albaranes de proveedor.
     *
     * @return lista de albaranes
     */
    @GetMapping
    public List<?> listar() {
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
        return albaraService.findById(id);
    }

    /**
     * Elimina un albarán de proveedor por su id.
     *
     * @param id identificador del albarán
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        albaraService.delete(id);
    }

    /**
     * Actualiza un albarán de proveedor existente.
     *
     * @param id identificador del albarán
     * @param dto nuevos datos del albarán
     */
    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody AlbaraProveidorDto dto) {
        albaraService.update(id, dto);
    }
}