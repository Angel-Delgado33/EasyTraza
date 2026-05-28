/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.Client;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la entidad {@link Client}.
 *
 * <p>
 * Proporciona acceso a operaciones CRUD y consultas personalizadas sobre
 * clientes.</p>
 */
public interface ClientRepository extends JpaRepository<Client, Long> {

    /**
     * Busca un cliente cuyo nombre contenga la cadena indicada, ignorando
     * mayúsculas y minúsculas.
     *
     * @param nombre texto parcial del nombre del cliente
     * @return cliente encontrado si existe
     */
    Optional<Client> findByNombreIgnoreCaseContaining(String nombre);
}
