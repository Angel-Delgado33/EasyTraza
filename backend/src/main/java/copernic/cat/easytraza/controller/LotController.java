/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.LotListDto;
import copernic.cat.easytraza.enums.EstatLot;
import copernic.cat.easytraza.service.LotService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/lots")
public class LotController {

    @Autowired
    private LotService lotService;

    @GetMapping
    public List<LotListDto> listarLots() {
        return lotService.findAll();
    }

    // 🔄 CAMBIAR ESTADO
    @PatchMapping("/{id}/estat")
    public ResponseEntity<?> canviarEstat(
            @PathVariable Long id,
            @RequestParam EstatLot estat,
            @RequestParam(defaultValue = "false") boolean forzar) {

        lotService.cambiarEstado(id, estat, forzar);
        return ResponseEntity.noContent().build();
    }
}
