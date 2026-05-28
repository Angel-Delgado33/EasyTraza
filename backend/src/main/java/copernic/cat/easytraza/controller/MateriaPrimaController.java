/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.entities.MateriaPrima;
import copernic.cat.easytraza.service.MateriaPrimaService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST encargado de la gestión de materias primas.
 *
 * <p>
 * Permite realizar operaciones CRUD sobre la entidad {@link MateriaPrima},
 * incluyendo creación, consulta, actualización y eliminación.</p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/materias-primas</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/materias-primas")
@CrossOrigin(origins = "*")
public class MateriaPrimaController {

    private static final Logger logger
            = LoggerFactory.getLogger(MateriaPrimaController.class);

    private final MateriaPrimaService service;

    public MateriaPrimaController(MateriaPrimaService service) {
        this.service = service;
    }

    /**
     * Obtiene todas las materias primas.
     *
     * @return lista de materias primas existentes
     */
    @GetMapping
    public List<MateriaPrima> getAll() {
        logger.info("Solicitud para obtener todas las materias primas");
        return service.getAll();
    }

    /**
     * Crea una nueva materia prima.
     *
     * @param m datos de la materia prima a crear
     * @return materia prima creada
     */
    @PostMapping
    public MateriaPrima create(@RequestBody MateriaPrima m) {
        logger.info("Materia prima creada correctamente con id {}", m.getId());
        return service.save(m);
    }

    /**
     * Elimina una materia prima por su id.
     *
     * @param id identificador de la materia prima
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        logger.warn("Solicitud para eliminar materia prima con id {}", id);
        service.delete(id);
        logger.info("Materia prima eliminada correctamente con id {}", id);
    }

    /**
     * Actualiza una materia prima existente.
     *
     * @param id identificador de la materia prima
     * @param mp datos actualizados de la materia prima
     * @return materia prima actualizada
     */
    @PutMapping("/{id}")
    public MateriaPrima update(@PathVariable Long id, @RequestBody MateriaPrima mp) {
        logger.info("Solicitud para actualizar materia prima con id {}", id);
        mp.setId(id);
        logger.info("Materia prima actualizada correctamente con id {}", id);
        return service.save(mp);
    }
}
