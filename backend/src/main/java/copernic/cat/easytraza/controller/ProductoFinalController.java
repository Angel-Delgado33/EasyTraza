/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.entities.ProductoFinal;
import copernic.cat.easytraza.service.ProductoFinalService;
import java.util.List;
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
 * Controlador REST encargado de la gestión de productos finales.
 *
 * <p>
 * Permite realizar operaciones CRUD sobre la entidad {@link ProductoFinal},
 * incluyendo creación, consulta, actualización y eliminación de productos
 * finales.</p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/productos-finales</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/productos-finales")
@CrossOrigin(origins = "*")
public class ProductoFinalController {

    private final ProductoFinalService service;

    public ProductoFinalController(ProductoFinalService service) {
        this.service = service;
    }

    /**
     * Obtiene todos los productos finales.
     *
     * @return lista de productos finales existentes
     */
    @GetMapping
    public List<ProductoFinal> getAll() {
        return service.getAll();
    }

    /**
     * Crea un nuevo producto final.
     *
     * @param p datos del producto final a crear
     * @return producto final creado
     */
    @PostMapping
    public ProductoFinal create(@RequestBody ProductoFinal p) {
        return service.save(p);
    }

    /**
     * Actualiza un producto final existente.
     *
     * @param id identificador del producto final
     * @param p datos actualizados del producto final
     * @return producto final actualizado
     */
    @PutMapping("/{id}")
    public ProductoFinal update(@PathVariable Long id, @RequestBody ProductoFinal p) {
        p.setId(id);
        return service.save(p);
    }

    /**
     * Elimina un producto final por su id.
     *
     * @param id identificador del producto final
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
