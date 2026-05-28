/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.AlbaraClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la entidad {@link AlbaraClient}.
 *
 * <p>Proporciona acceso a operaciones CRUD y consultas básicas
 * sobre los albaranes de cliente.</p>
 */
@Repository
public interface AlbaraClientRepository extends JpaRepository<AlbaraClient, Long> {}