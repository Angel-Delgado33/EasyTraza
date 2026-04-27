/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.LotListDto;
import copernic.cat.easytraza.entities.Lot;
import copernic.cat.easytraza.enums.EstatLot;
import copernic.cat.easytraza.repository.LotRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author angel
 */
@Service
public class LotService {

    @Autowired
    private LotRepository lotRepository;

    @Transactional
    public void cambiarEstado(Long lotId, EstatLot nouEstat, boolean forzarCierre) {

        Lot lot = lotRepository.findById(lotId)
                .orElseThrow(() -> new RuntimeException("Lote no encontrado"));

        // 👉 SOLO SI QUIERE ABRIR
        if (nouEstat == EstatLot.ABIERTO) {

            Optional<Lot> abiertoExistente
                    = lotRepository.findByMateriaPrimaIdAndEstat(
                            lot.getMateriaPrima().getId(),
                            EstatLot.ABIERTO
                    );

            if (abiertoExistente.isPresent()
                    && !abiertoExistente.get().getLoteId().equals(lotId)) {

                if (!forzarCierre) {
                    throw new RuntimeException("YA_HAY_LOTE_ABIERTO");
                }

                // 🔥 cerrar el anterior
                Lot anterior = abiertoExistente.get();
                anterior.setEstat(EstatLot.ACABADO);
                lotRepository.save(anterior);
            }
        }

        lot.setEstat(nouEstat);
        lotRepository.save(lot);
    }

    private LotListDto toListDto(Lot l) {

        LotListDto dto = new LotListDto();

        dto.setLoteId(l.getLoteId());
        dto.setLoteCodigo(l.getLoteCodigo());
        dto.setEstat(l.getEstat().name());

        dto.setMateriaPrimaId(l.getMateriaPrima().getId());
        dto.setMateriaPrimaNombre(l.getMateriaPrima().getNombre());

        dto.setAlbaraId(l.getAlbara().getId());
        dto.setAlbaraNumero(l.getAlbara().getNumeroAlbara());

        dto.setQuantitat(l.getQuantitat());
        dto.setDataConsumPreferent(l.getDataConsumPreferent());

        return dto;
    }

    public List<LotListDto> findAll() {

        return lotRepository.findAll()
                .stream()
                .map(this::toListDto)
                .collect(Collectors.toList());
    }
}
