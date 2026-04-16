/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.UsuariCardDto;
import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.repository.UsuariRepository;
import copernic.cat.easytraza.service.UsuariService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/usuaris")
@CrossOrigin(origins = "*")
public class UsuariController {

    @Autowired
    private UsuariService service;

    @Autowired
    private UsuariRepository repo;

    private Usuari getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return repo.findByEmail(email).orElseThrow();
    }

    @GetMapping
    public List<UsuariCardDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuari> getById(@PathVariable Long id) {
        Usuari u = service.getById(id);
        if (u == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(u);
    }

    @PostMapping
    public ResponseEntity<Usuari> create(@RequestBody Usuari u) {
        Usuari currentUser = getCurrentUser();
        return ResponseEntity.status(201).body(service.save(u, currentUser));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuari> update(@PathVariable Long id, @RequestBody Usuari u) {
        u.setId(id);
        Usuari currentUser = getCurrentUser();
        return ResponseEntity.ok(service.save(u, currentUser));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Usuari currentUser = getCurrentUser();
        service.delete(id, currentUser);
        return ResponseEntity.ok().build();
    }
}
