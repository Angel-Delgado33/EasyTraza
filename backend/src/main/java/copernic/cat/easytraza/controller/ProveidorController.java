/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.entities.Proveidor;
import copernic.cat.easytraza.service.ProveidorService;
import java.util.List;

import jakarta.validation.Valid;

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
@RequestMapping("/api/proveedores")
@CrossOrigin(origins = "*")
public class ProveidorController {

    private final ProveidorService service;

    public ProveidorController(ProveidorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Proveidor> getAll() {
        return service.getAll();
    }

    // CREATE
    @PostMapping
    public Proveidor create(@Valid @RequestBody Proveidor p) {
        return service.save(p);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Proveidor update(@PathVariable Long id, @Valid @RequestBody Proveidor p) {
        p.setId(id);
        return service.save(p);
    }
}