/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.Usuari;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import copernic.cat.easytraza.repository.UsuariRepository;

/**
 *
 * @author angel
 */
@Service
public class UsuariService {

    @Autowired
    private UsuariRepository repo;

    public List<Usuari> getAll() {
        return repo.findAll();
    }

    public Usuari save(Usuari u) {
        return repo.save(u);
    }

    public Usuari getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
       repo.deleteById(id);
    }
}