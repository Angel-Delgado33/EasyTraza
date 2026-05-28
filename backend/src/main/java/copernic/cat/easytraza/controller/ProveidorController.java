/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.entities.Proveidor;
import copernic.cat.easytraza.service.ProveidorService;
import java.util.List;

import jakarta.validation.Valid;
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
 * Controlador REST encargado de la gestión de proveedores.
 *
 * <p>
 * Permite realizar operaciones CRUD sobre la entidad {@link Proveidor},
 * incluyendo creación, consulta, actualización y eliminación de
 * proveedores.</p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/proveedores</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/proveedores")
@CrossOrigin(origins = "*")
public class ProveidorController {

    private static final Logger logger
            = LoggerFactory.getLogger(ProveidorController.class);

    private final ProveidorService service;

    public ProveidorController(ProveidorService service) {
        this.service = service;
    }

    /**
     * Obtiene todos los proveedores.
     *
     * @return lista de proveedores existentes
     */
    @GetMapping
    public List<Proveidor> getAll() {
        logger.info("Solicitud para obtener todos los proveedores");
        return service.getAll();
    }

    /**
     * Crea un nuevo proveedor.
     *
     * @param p datos del proveedor a crear
     * @return proveedor creado
     */
    @PostMapping
    public Proveidor create(@Valid @RequestBody Proveidor p) {
        logger.info("Proveedor creado correctamente con id {}", p.getId());
        return service.save(p);
    }

    /**
     * Elimina un proveedor por su id.
     *
     * @param id identificador del proveedor
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        logger.warn("Solicitud para eliminar proveedor con id {}", id);
        service.delete(id);
        logger.info("Proveedor eliminado correctamente con id {}", id);
    }

    /**
     * Actualiza un proveedor existente.
     *
     * @param id identificador del proveedor
     * @param p datos actualizados del proveedor
     * @return proveedor actualizado
     */
    @PutMapping("/{id}")
    public Proveidor update(@PathVariable Long id, @Valid @RequestBody Proveidor p) {
        logger.info("Solicitud para actualizar proveedor con id {}", id);
        p.setId(id);
        logger.info("Proveedor actualizado correctamente con id {}", id);
        return service.save(p);
    }
}
