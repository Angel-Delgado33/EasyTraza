/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.entities.Usuari;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import copernic.cat.easytraza.service.UsuariService;
import org.springframework.web.bind.annotation.DeleteMapping;

/**
 *
 * @author angel
 */
@RestController
@RequestMapping("/usuaris")
@CrossOrigin(origins = "*")
public class UsuariController {

    @Autowired
    private UsuariService service;

    // 🔹 Obtener todos
    @GetMapping
    public List<Usuari> getAll() {
        return service.getAll();
    }

    // 🔹 Obtener por ID (login simulado)
    @GetMapping("/{id}")
    public ResponseEntity<Usuari> getById(@PathVariable Long id) {
        Usuari u = service.getById(id);

        if (u == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(u);
    }

    // 🔹 Crear usuario
    @PostMapping
    public ResponseEntity<Usuari> create(@RequestBody Usuari u) {
        return ResponseEntity.ok(service.save(u));
    }

    // 🔹 Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
