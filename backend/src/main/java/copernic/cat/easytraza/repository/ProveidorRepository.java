/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.Proveidor;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author angel
 */
public interface ProveidorRepository extends JpaRepository<Proveidor, Long> {
    
    Optional<Proveidor> findByNombreIgnoreCaseContaining(String nombre);
}
