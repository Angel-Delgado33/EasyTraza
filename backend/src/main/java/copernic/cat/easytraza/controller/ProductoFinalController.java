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

    @GetMapping
    public List<ProductoFinal> getAll() {
        return service.getAll();
    }

    @PostMapping
    public ProductoFinal create(@RequestBody ProductoFinal p) {
        return service.save(p);
    }

    @PutMapping("/{id}")
    public ProductoFinal update(@PathVariable Long id, @RequestBody ProductoFinal p) {
        p.setId(id);
        return service.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
