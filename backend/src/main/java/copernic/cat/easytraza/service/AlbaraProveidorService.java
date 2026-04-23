/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.AlbaraProveidorDto;
import copernic.cat.easytraza.dtos.LotDto;
import copernic.cat.easytraza.entities.AlbaraProveidor;
import copernic.cat.easytraza.entities.Lot;
import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.enums.EstatLot;
import copernic.cat.easytraza.repository.AlbaraProveidorRepository;
import copernic.cat.easytraza.repository.MateriaPrimaRepository;
import copernic.cat.easytraza.repository.ProveidorRepository;
import copernic.cat.easytraza.repository.UsuariRepository;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 *
 * @author angel
 */
@Service
public class AlbaraProveidorService {

    @Autowired
    private ProveidorRepository proveidorRepository;

    @Autowired
    private MateriaPrimaRepository materiaPrimaRepository;

    @Autowired
    private AlbaraProveidorRepository albaraRepo;
    @Autowired
    private UsuariRepository usuariRepository;

    // ================= CREATE =================
    @Transactional
    public void crearAlbara(AlbaraProveidorDto dto) {

        AlbaraProveidor albara = new AlbaraProveidor();

        albara.setNumeroAlbara(dto.getNumeroAlbara());
        albara.setDataEntrada(dto.getDataEntrada());

        albara.setProveidor(
                proveidorRepository.findById(dto.getProveidorId())
                        .orElseThrow()
        );

        //QUIÉN LO CREA / RECIBE
        albara.setCreatPer(getCurrentUser());

        List<Lot> lots = new ArrayList<>();

        for (LotDto l : dto.getLots()) {

            Lot lot = new Lot();

            lot.setLoteCodigo(l.getLoteCodigo());
            lot.setMateriaPrima(
                    materiaPrimaRepository.findById(l.getMateriaPrimaId())
                            .orElseThrow()
            );

            lot.setEstat(l.getEstat() != null ? l.getEstat() : EstatLot.DISPONIBLE);
            lot.setDataConsumPreferent(l.getDataConsumPreferent());
            lot.setQuantitat(l.getQuantitat());

            lot.setAlbara(albara);
            lots.add(lot);
        }

        albara.setLots(lots);

        albaraRepo.save(albara);
    }

    // ================= UPDATE =================
    @Transactional
    public void update(Long id, AlbaraProveidorDto dto) {

        AlbaraProveidor albara = albaraRepo.findById(id)
                .orElseThrow();

        albara.setNumeroAlbara(dto.getNumeroAlbara());
        albara.setDataEntrada(dto.getDataEntrada());

        albara.setProveidor(
                proveidorRepository.findById(dto.getProveidorId())
                        .orElseThrow()
        );

        Map<Long, Lot> existentes = albara.getLots()
                .stream()
                .collect(Collectors.toMap(Lot::getLoteId, l -> l));

        List<Lot> resultado = new ArrayList<>();

        for (LotDto l : dto.getLots()) {

            Lot lot;

            // ================= UPDATE =================
            if (l.getLoteId() != null && existentes.containsKey(l.getLoteId())) {

                lot = existentes.get(l.getLoteId());

            } else {

                // ================= CREATE =================
                lot = new Lot();
                lot.setAlbara(albara);
            }

            lot.setLoteCodigo(l.getLoteCodigo());

            lot.setMateriaPrima(
                    materiaPrimaRepository.findById(l.getMateriaPrimaId())
                            .orElseThrow()
            );

            lot.setEstat(l.getEstat() != null ? l.getEstat() : EstatLot.DISPONIBLE);
            lot.setDataConsumPreferent(l.getDataConsumPreferent());
            lot.setQuantitat(l.getQuantitat());

            resultado.add(lot);
        }

        // ❌ NO CLEAR
        albara.getLots().clear();
        albara.getLots().addAll(resultado);

        albaraRepo.save(albara);
    }

    // ================= SAFE ENUM PARSER =================
    private EstatLot parseEstat(String estat) {

        if (estat == null || estat.isBlank()) {
            return EstatLot.DISPONIBLE;
        }

        try {
            return EstatLot.valueOf(estat.trim().toUpperCase());
        } catch (Exception e) {
            return EstatLot.DISPONIBLE;
        }
    }

    // ================= READ =================
    public List<AlbaraProveidorDto> findAll() {
        return albaraRepo.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public AlbaraProveidorDto findById(Long id) {
        AlbaraProveidor albara = albaraRepo.findById(id)
                .orElseThrow();

        return toDto(albara);
    }

    private AlbaraProveidorDto toDto(AlbaraProveidor a) {

        AlbaraProveidorDto dto = new AlbaraProveidorDto();

        dto.setId(a.getId());
        dto.setNumeroAlbara(a.getNumeroAlbara());
        dto.setDataEntrada(a.getDataEntrada());
        dto.setProveidorId(a.getProveidor().getId());

        List<LotDto> lots = a.getLots().stream().map(l -> {

            LotDto dtoLot = new LotDto();

            dtoLot.setLoteId(l.getLoteId()); // 👈 IMPORTANTE
            dtoLot.setLoteCodigo(l.getLoteCodigo());

            dtoLot.setMateriaPrimaId(l.getMateriaPrima().getId());
            dtoLot.setEstat(l.getEstat());
            dtoLot.setDataConsumPreferent(l.getDataConsumPreferent());
            dtoLot.setQuantitat(l.getQuantitat());
            dto.setCreatPerId(a.getCreatPer().getId());
            dto.setCreatPerNom(a.getCreatPer().getNombreCompleto());

            return dtoLot;

        }).toList();

        dto.setLots(lots);

        return dto;
    }

    // ================= DELETE =================
    @Transactional
    public void delete(Long id) {
        albaraRepo.deleteById(id);
    }

    private Usuari getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return usuariRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}
