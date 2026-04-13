/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import entities.Usuari;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author angel
 */
public interface UsuariRepository extends JpaRepository<Usuari, Long> {
}
