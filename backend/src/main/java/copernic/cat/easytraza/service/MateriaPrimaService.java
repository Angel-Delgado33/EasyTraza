/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.MateriaPrima;
import copernic.cat.easytraza.repository.MateriaPrimaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author angel
 */
@Service
public class MateriaPrimaService {

    private final MateriaPrimaRepository repo;

    public MateriaPrimaService(MateriaPrimaRepository repo) {
        this.repo = repo;
    }

    public List<MateriaPrima> getAll() {
        return repo.findAll();
    }

    /* =========================
       SAVE (CREATE + UPDATE)
    ========================= */
    public MateriaPrima save(MateriaPrima m) {

        if (m.getNombre() == null || m.getNombre().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "EMPTY_NAME"
            );
        }

        Optional<MateriaPrima> existing = repo.findByNombre(m.getNombre());

        if (existing.isPresent()) {
            if (m.getId() == null || !existing.get().getId().equals(m.getId())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "DUPLICATE_NAME"
                );

            }
        }

        return repo.save(m);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Optional<MateriaPrima> findByNombre(String nombre) {
        return repo.findByNombreIgnoreCaseContaining(nombre);
    }

    private String normalizar(String s) {
        return s == null ? ""
                : s.toLowerCase()
                        .replaceAll("[^a-z0-9 ]", "")
                        .replaceAll("\\s+", " ")
                        .trim();
    }

    public Optional<MateriaPrima> findBestMatch(String nombreOCR) {

        String normalizadoOCR = normalizar(nombreOCR);

        return repo.findAll().stream()
                .filter(m -> normalizar(m.getNombre()).equals(normalizadoOCR)
                || normalizar(m.getNombre()).contains(normalizadoOCR)
                || normalizadoOCR.contains(normalizar(m.getNombre())))
                .findFirst();
    }
}
