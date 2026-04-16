/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.UsuariCardDto;
import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.enums.UsuariRol;
import copernic.cat.easytraza.mapper.UsuariMapper;
import java.util.List;
import org.springframework.stereotype.Service;
import copernic.cat.easytraza.repository.UsuariRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;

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

    /* ===== GET ALL PARA TARJETAS DE ENTRADA ===== */
    public List<UsuariCardDto> getAll() {
    return repo.findAll()
            .stream()
            .map(UsuariMapper::toCardDto)
            .toList();
}

    /* ===== GET BY ID ===== */
    public Usuari getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    /* ===== SAVE (CREATE / UPDATE CON SEGURIDAD) ===== */
    public Usuari save(Usuari u, Usuari currentUser) {

        // ================= CREATE =================
        if (u.getId() == null) {

            if (currentUser.getRol() != UsuariRol.ADMIN) {
                throw new RuntimeException("Solo un admin puede crear usuarios");
            }

            u.setPassword(passwordEncoder.encode(u.getPassword()));
            return repo.save(u);
        }

        // ================= UPDATE =================
        Usuari existing = repo.findById(u.getId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        boolean esAdmin = currentUser.getRol() == UsuariRol.ADMIN;
        boolean esMismoUsuario = existing.getId().equals(currentUser.getId());

        if (!esAdmin && !esMismoUsuario) {
            throw new RuntimeException("No puedes editar este usuario");
        }

        // ===== CAMPOS =====
        existing.setNombreCompleto(u.getNombreCompleto());
        existing.setEmail(u.getEmail());
        existing.setRol(u.getRol());

        // ===== PASSWORD =====
        if (u.getPassword() != null && !u.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(u.getPassword()));
        }

        return repo.save(existing);
    }

    /* ===== DELETE ===== */
    public void delete(Long id, Usuari currentUser) {

        if (currentUser.getRol() != UsuariRol.ADMIN) {
            throw new RuntimeException("Solo un admin puede eliminar usuarios");
        }

        if (id == 1) {
            throw new RuntimeException("No se puede eliminar el admin principal");
        }

        repo.deleteById(id);
    }

    /* ===== LOGIN ===== */
    public Usuari login(String email, String password) {

        Usuari user = repo.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return null;
        }

        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }

        return null;
    }
}