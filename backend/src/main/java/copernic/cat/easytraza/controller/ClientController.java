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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger logger
            = LoggerFactory.getLogger(ClientController.class);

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
        logger.info("Solicitud para obtener todos los clientes");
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
        logger.info("Solicitud para obtener cliente con id {}", id);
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
        logger.info(
                "Cliente creado correctamente"
        );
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
        logger.info("Solicitud para actualizar cliente con id {}", id);
        c.setId(id);
        logger.info(
                "Cliente actualizado correctamente con id {}",
                id
        );
        return service.save(c);
    }

    /**
     * Elimina un cliente por su id.
     *
     * @param id identificador del cliente
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        logger.warn("Solicitud para eliminar cliente con id {}", id);
        service.delete(id);
        logger.info(
                "Cliente eliminado correctamente con id {}",
                id
        );
    }
}
