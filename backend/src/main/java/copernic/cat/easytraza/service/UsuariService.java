/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.UsuariAdminDto;
import copernic.cat.easytraza.dtos.UsuariCardDto;
import copernic.cat.easytraza.dtos.UsuariUpdateDto;
import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.enums.UsuariRol;
import copernic.cat.easytraza.mapper.UsuariMapper;
import java.util.List;
import org.springframework.stereotype.Service;
import copernic.cat.easytraza.repository.UsuariRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author angel
 */
@Service
public class UsuariService {

    @Autowired
    private UsuariRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /* ===== GET ALL ===== */
    public List<UsuariAdminDto> getAll() {
        return repo.findAll()
                .stream()
                .map(u -> new UsuariAdminDto(
                        u.getId(),
                        u.getNombreCompleto(),
                        u.getEmail(),
                        u.getRol()
                ))
                .toList();
    }

    /* ===== GET BY ID ===== */
    public Usuari getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    /* ===== CREATE ===== */
    public Usuari create(Usuari u) {

        if (u.getPassword() == null || u.getPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }

        if (u.getRol() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El rol es obligatorio");
        }

        if (repo.findByEmail(u.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El email ya está en uso");
        }

        u.setPassword(passwordEncoder.encode(u.getPassword()));

        return repo.save(u);
    }

    /* ===== UPDATE ===== */
   public Usuari update(Long id, UsuariUpdateDto dto) {

    Usuari existing = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    if (!existing.getEmail().equals(dto.getEmail())
            && repo.findByEmail(dto.getEmail()).isPresent()) {
        throw new RuntimeException("El email ya está en uso");
    }

    existing.setNombreCompleto(dto.getNombreCompleto());
    existing.setEmail(dto.getEmail());
    existing.setRol(dto.getRol());

    if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
        existing.setPassword(passwordEncoder.encode(dto.getPassword()));
    }

    return repo.save(existing);
}

    /* ===== DELETE ===== */
public void delete(Long id, String currentEmail) {

    Usuari userToDelete = repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

    // 🚫 NO permitir borrarte a ti mismo
    if (userToDelete.getEmail().equals(currentEmail)) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No puedes eliminar tu propio usuario");
    }

    if (id == 1) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se puede eliminar el admin principal");
    }

    repo.deleteById(id);
}
}