/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.entities.Client;
import copernic.cat.easytraza.entities.Proveidor;
import copernic.cat.easytraza.service.ClientService;
import copernic.cat.easytraza.service.ProveidorService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST encargado de la gestión de clientes.
 *
 * <p>
 * Permite realizar operaciones CRUD sobre la entidad {@link Client}: creación,
 * consulta, actualización y eliminación de clientes.</p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/clientes</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    /**
     * Obtiene todos los clientes.
     *
     * @return lista de clientes existentes
     */
    @GetMapping
    public List<Client> getAll() {
        return service.getAll();
    }

    /**
     * Obtiene un cliente por su identificador.
     *
     * @param id identificador del cliente
     * @return cliente encontrado
     */
    @GetMapping("/{id}")
    public Client getById(@PathVariable Long id) {
        return service.getById(id);
    }

    /**
     * Crea un nuevo cliente.
     *
     * @param c datos del cliente a crear
     * @return cliente creado
     */
    @PostMapping
    public Client create(@Valid @RequestBody Client c) {
        return service.save(c);
    }

    /**
     * Actualiza un cliente existente.
     *
     * @param id identificador del cliente
     * @param c datos actualizados del cliente
     * @return cliente actualizado
     */
    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @Valid @RequestBody Client c) {
        c.setId(id);
        return service.save(c);
    }

    /**
     * Elimina un cliente por su id.
     *
     * @param id identificador del cliente
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
