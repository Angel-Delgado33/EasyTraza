/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.LiniaProduccioDTO;
import copernic.cat.easytraza.entities.AlbaraClient;
import copernic.cat.easytraza.entities.LiniaProduccio;
import copernic.cat.easytraza.entities.Lot;
import copernic.cat.easytraza.enums.EstatAlbaraClient;
import copernic.cat.easytraza.enums.EstatLot;
import copernic.cat.easytraza.repository.AlbaraClientRepository;
import copernic.cat.easytraza.repository.LiniaProduccioRepository;
import copernic.cat.easytraza.repository.LotRepository;
import copernic.cat.easytraza.repository.ProductoFinalRepository;
import copernic.cat.easytraza.repository.UsuariRepository;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author angel
 */
@Service
@Transactional
public class LiniaProduccioService {

    private final LiniaProduccioRepository liniaRepo;
    private final AlbaraClientRepository albaraRepo;
    private final ProductoFinalRepository productoRepo;
    private final UsuariRepository usuariRepo;
    private final LotRepository lotRepo;

    public LiniaProduccioService(
            LiniaProduccioRepository liniaRepo,
            AlbaraClientRepository albaraRepo,
            ProductoFinalRepository productoRepo,
            UsuariRepository usuariRepo,
            LotRepository lotRepo
    ) {
        this.liniaRepo = liniaRepo;
        this.albaraRepo = albaraRepo;
        this.productoRepo = productoRepo;
        this.usuariRepo = usuariRepo;
        this.lotRepo = lotRepo;
    }

    // =========================
    // GET ALL
    // =========================
    public List<LiniaProduccio> findAll() {
        return liniaRepo.findAll();
    }

    // =========================
    // GET BY ID
    // =========================
    public LiniaProduccio findById(Long id) {
        return liniaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Línia no trobada"));
    }

    // =========================
    // CREATE LINIA
    // =========================
    @Transactional
public LiniaProduccio create(Long albaraId, LiniaProduccioDTO dto) {

    AlbaraClient albara = albaraRepo.findById(albaraId)
            .orElseThrow(() -> new RuntimeException("Albarà no trobat"));

    if (albara.getEstat() == EstatAlbaraClient.LLIURAT) {
        throw new RuntimeException("Albarà lliurat");
    }

    if (dto.getQuantitat() <= 0) {
        throw new RuntimeException("Quantitat invàlida");
    }

    LiniaProduccio linia = new LiniaProduccio();

    linia.setProductoFinal(
            productoRepo.findById(dto.getProductoFinalId())
                    .orElseThrow(() -> new RuntimeException("Producte no trobat"))
    );

    linia.setUsuari(
            usuariRepo.findById(dto.getUsuariId())
                    .orElseThrow(() -> new RuntimeException("Usuari no trobat"))
    );

    linia.setQuantitat(dto.getQuantitat());

    linia.setAlbaraClient(albara);

    // 🔥 SIEMPRE snapshot de lotes abiertos en ese momento
    List<Lot> lotsAbiertos = lotRepo.findByEstat(EstatLot.ABIERTO);

    if (lotsAbiertos.isEmpty()) {
        throw new RuntimeException("No hi ha lots oberts");
    }

    // 🔥 IMPORTANTE: inicializar colección
    List<Lot> lots = new ArrayList<>();

    for (Lot lot : lotsAbiertos) {
        lots.add(lot);
        lot.getLinies().add(linia); // mantener consistencia bidireccional
    }

    linia.setLots(lots);

    albara.addLinia(linia);

    return liniaRepo.save(linia);
}

    // =========================
    // UPDATE LINIA
    // =========================
    public LiniaProduccio update(Long id, Long productoId, Long usuariId, int quantitat) {

        LiniaProduccio existing = findById(id);

        if (existing.getAlbaraClient().getEstat() == EstatAlbaraClient.LLIURAT) {
            throw new RuntimeException("Albarà lliurat");
        }

        if (quantitat <= 0) {
            throw new RuntimeException("Quantitat invàlida");
        }

        existing.setQuantitat(quantitat);

        existing.setProductoFinal(
                productoRepo.findById(productoId)
                        .orElseThrow(() -> new RuntimeException("Producte no trobat"))
        );

        existing.setUsuari(
                usuariRepo.findById(usuariId)
                        .orElseThrow(() -> new RuntimeException("Usuari no trobat"))
        );

        return liniaRepo.save(existing);
    }

    // =========================
    // DELETE LINIA
    // =========================
    public void delete(Long id) {

        LiniaProduccio linia = findById(id);

        AlbaraClient albara = linia.getAlbaraClient();

        if (albara != null
                && albara.getEstat() != null
                && albara.getEstat().name().equals("LLIURAT")) {
            throw new RuntimeException("No es pot eliminar línia d'albarà lliurat");
        }

        liniaRepo.delete(linia);
    }
    public LiniaProduccio asignarLotsAbiertos(LiniaProduccio linia) {

    List<Lot> lots = lotRepo.findByEstat(EstatLot.ABIERTO);

    if (lots.isEmpty()) {
        throw new RuntimeException("No hi ha lots oberts");
    }

    linia.setLots(new ArrayList<>(lots));

    for (Lot lot : lots) {
        lot.getLinies().add(linia);
    }

    return linia;
}
    public List<LiniaProduccio> findByLot(Long lotId) {

    return findAll()
            .stream()
            .filter(l ->
                    l.getLots() != null &&
                    l.getLots().stream()
                            .anyMatch(lot -> lot.getLoteId().equals(lotId))
            )
            .toList();
}
}
