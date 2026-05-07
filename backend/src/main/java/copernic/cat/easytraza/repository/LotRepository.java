/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.repository;

import copernic.cat.easytraza.entities.Lot;
import copernic.cat.easytraza.enums.EstatLot;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author angel
 */
public interface LotRepository extends JpaRepository<Lot, Long> {
    List<Lot> findByMateriaPrimaIdAndEstat(Long materiaId, EstatLot estat);
    
    List<Lot> findByEstat(EstatLot estat);
}
