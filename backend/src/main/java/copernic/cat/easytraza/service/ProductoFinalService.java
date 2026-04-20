/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.ProductoFinal;
import copernic.cat.easytraza.repository.ProductoFinalRepository;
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
public class ProductoFinalService {

    private final ProductoFinalRepository repo;

    public ProductoFinalService(ProductoFinalRepository repo) {
        this.repo = repo;
    }

    public List<ProductoFinal> getAll() {
        return repo.findAll();
    }

    public ProductoFinal save(ProductoFinal p) {

        if (p.getNombre() == null || p.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "EMPTY_NAME");
        }

        Optional<ProductoFinal> existing = repo.findByNombre(p.getNombre());

        if (existing.isPresent()) {
            if (p.getId() == null || !existing.get().getId().equals(p.getId())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "DUPLICATE_NAME");
            }
        }

        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }  
}
