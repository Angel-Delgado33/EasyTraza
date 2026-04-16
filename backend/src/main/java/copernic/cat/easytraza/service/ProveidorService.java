/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.Proveidor;
import copernic.cat.easytraza.repository.ProveidorRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author angel
 */
@Service
public class ProveidorService {
     private final ProveidorRepository repo;

    public ProveidorService(ProveidorRepository repo) {
        this.repo = repo;
    }

    public List<Proveidor> getAll() {
        return repo.findAll();
    }

    public Proveidor save(Proveidor p) {
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
