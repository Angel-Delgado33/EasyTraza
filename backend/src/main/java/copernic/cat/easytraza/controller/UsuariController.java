/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.UsuariAdminDto;
import copernic.cat.easytraza.dtos.UsuariCardDto;
import copernic.cat.easytraza.dtos.UsuariCreateDto;
import copernic.cat.easytraza.dtos.UsuariUpdateDto;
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

    @GetMapping
    public List<UsuariAdminDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuari> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<Usuari> create(@Valid @RequestBody UsuariCreateDto dto) {

        Usuari u = new Usuari();
        u.setNombreCompleto(dto.getNombreCompleto());
        u.setEmail(dto.getEmail());
        u.setPassword(dto.getPassword());
        u.setRol(dto.getRol());

        return ResponseEntity.status(201).body(service.create(u));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuari> update(
            @PathVariable Long id,
            @RequestBody UsuariUpdateDto dto) {

        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        service.delete(id, email);

        return ResponseEntity.ok().build();
    }
}
