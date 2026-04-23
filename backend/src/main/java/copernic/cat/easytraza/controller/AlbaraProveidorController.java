/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.AlbaraProveidorDto;
import copernic.cat.easytraza.service.AlbaraProveidorService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/albaranes")
public class AlbaraProveidorController {

    @Autowired
    private AlbaraProveidorService albaraService;

    // ➕ CREAR ALBARÁN
    @PostMapping
    public void crearAlbara(@RequestBody AlbaraProveidorDto dto) {
        albaraService.crearAlbara(dto);
    }

    // 📋 LISTAR ALBARANES (para pantalla web)
    @GetMapping
    public List<?> listar() {
        return albaraService.findAll(); // luego lo hacemos bien con DTO
    }

    // 👁 VER DETALLE
    @GetMapping("/{id}")
    public AlbaraProveidorDto getById(@PathVariable Long id) {
        return albaraService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        albaraService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody AlbaraProveidorDto dto) {
        albaraService.update(id, dto);
    }

}
