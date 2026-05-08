/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.AlbaraClientDTO;
import copernic.cat.easytraza.dtos.LiniaProduccioDTO;
import copernic.cat.easytraza.entities.AlbaraClient;
import copernic.cat.easytraza.entities.LiniaProduccio;
import copernic.cat.easytraza.entities.Lot;
import copernic.cat.easytraza.enums.EstatAlbaraClient;
import copernic.cat.easytraza.service.AlbaraClientService;
import copernic.cat.easytraza.service.LiniaProduccioService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/albara-client")
@CrossOrigin(origins = "*")
public class AlbaraClientController {

    private final AlbaraClientService albaraService;
    private final LiniaProduccioService liniaService;

    public AlbaraClientController(
            AlbaraClientService albaraService,
            LiniaProduccioService liniaService
    ) {
        this.albaraService = albaraService;
        this.liniaService = liniaService;
    }

    // =========================
    // ALBARANES
    // =========================
    @GetMapping
    public ResponseEntity<List<AlbaraClient>> findAll() {
        return ResponseEntity.ok(albaraService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlbaraClient> findById(@PathVariable Long id) {
        return ResponseEntity.ok(albaraService.findById(id));
    }

    @PostMapping
    public ResponseEntity<AlbaraClient> create(@RequestBody AlbaraClientDTO dto) {
        return ResponseEntity.ok(albaraService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlbaraClient> update(
            @PathVariable Long id,
            @RequestBody AlbaraClientDTO dto
    ) {
        return ResponseEntity.ok(albaraService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        albaraService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/entregar")
    public ResponseEntity<AlbaraClient> entregar(@PathVariable Long id) {
        return ResponseEntity.ok(albaraService.entregar(id));
    }

    // =========================
    // LINEAS PRODUCCION
    // =========================
    @GetMapping("/linies")
    public ResponseEntity<List<LiniaProduccio>> getAllLinies() {
        return ResponseEntity.ok(liniaService.findAll());
    }

    @GetMapping("/linies/{id}")
    public ResponseEntity<LiniaProduccio> getLiniaById(@PathVariable Long id) {
        return ResponseEntity.ok(liniaService.findById(id));
    }

    @PostMapping("/{albaraId}/linies")
    public ResponseEntity<LiniaProduccio> createLinia(
            @PathVariable Long albaraId,
            @RequestBody LiniaProduccioDTO dto
    ) {
        return ResponseEntity.ok(liniaService.create(albaraId, dto));
    }

    @DeleteMapping("/linies/{id}")
    public ResponseEntity<Void> deleteLinia(@PathVariable Long id) {

        liniaService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/estat")
    public ResponseEntity<?> cambiarEstat(
            @PathVariable Long id,
            @RequestParam EstatAlbaraClient estat
    ) {
        try {
            return ResponseEntity.ok(albaraService.cambiarEstat(id, estat));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @GetMapping("/linies/lot/{lotId}")
public ResponseEntity<List<LiniaProduccio>> getLiniesByLot(
        @PathVariable Long lotId
) {
    return ResponseEntity.ok(
            liniaService.findByLot(lotId)
    );
}
}
