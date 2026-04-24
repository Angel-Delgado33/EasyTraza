/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.Client;
import copernic.cat.easytraza.repository.ClientRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 *
 * @author angel
 */
@Service
public class ClientService {

    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public List<Client> getAll() {
        return repo.findAll();
    }

    public Client getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Client save(Client c) {
        return repo.save(c);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Optional<Client> findByNombre(String nombre) {
        return repo.findByNombreIgnoreCaseContaining(nombre);
    }

    public Optional<Client> findBestMatch(String nombreOCR) {

        String nOCR = normalizar(nombreOCR);

        return repo.findAll().stream()
                .filter(c -> normalizar(c.getNombre()).contains(nOCR)
                        || nOCR.contains(normalizar(c.getNombre())))
                .findFirst();
    }

    private String normalizar(String s) {
        return s == null ? ""
                : s.toLowerCase()
                        .replaceAll("[^a-z0-9 ]", "")
                        .replaceAll("\\s+", " ")
                        .trim();
    }
}
