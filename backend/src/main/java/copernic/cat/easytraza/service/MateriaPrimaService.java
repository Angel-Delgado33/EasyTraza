/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.MateriaPrima;
import copernic.cat.easytraza.repository.MateriaPrimaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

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

    public MateriaPrima save(MateriaPrima m) {
        return repo.save(m);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
