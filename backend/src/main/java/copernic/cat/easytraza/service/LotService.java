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
    public CambioEstadoResponse cambiarEstado(Long lotId, EstatLot nouEstat, boolean forzarCierre) {

        Lot lot = lotRepository.findById(lotId)
                .orElseThrow(() -> new RuntimeException("Lote no encontrado"));

        if (nouEstat == EstatLot.ABIERTO) {

            List<Lot> abiertos = lotRepository
                    .findByMateriaPrimaIdAndEstat(
                            lot.getMateriaPrima().getId(),
                            EstatLot.ABIERTO
                    );

            // buscar otros distintos al actual
            boolean hayOtro = abiertos.stream()
                    .anyMatch(l -> !l.getLoteId().equals(lotId));

            // 🔴 CASO 1: hay conflicto y NO forzar → avisar frontend
            if (hayOtro && !forzarCierre) {
                return new CambioEstadoResponse(
                        true,
                        "YA_HAY_LOTE_ABIERTO"
                );
            }

            // 🟡 CASO 2: hay conflicto y SÍ forzar → cerrar anteriores
            if (hayOtro && forzarCierre) {

                for (Lot l : abiertos) {
                    if (!l.getLoteId().equals(lotId)) {
                        l.setEstat(EstatLot.ACABADO);
                        lotRepository.save(l);
                    }
                }
            }
        }

        // 🟢 actualizar lote actual
        lot.setEstat(nouEstat);
        lotRepository.save(lot);

        return new CambioEstadoResponse(false, "OK");
    }

    // DTO de respuesta (puedes moverlo a carpeta dto si quieres)
    public static class CambioEstadoResponse {
        public boolean conflicto;
        public String mensaje;

        public CambioEstadoResponse(boolean conflicto, String mensaje) {
            this.conflicto = conflicto;
            this.mensaje = mensaje;
        }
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
        
        dto.setDataEntradaAlbara(l.getAlbara().getDataEntrada());

        return dto;
    }

    public List<LotListDto> findAll() {
        return lotRepository.findAll()
                .stream()
                .map(this::toListDto)
                .collect(Collectors.toList());
    }
    
    public List<LotListDto> findByLinia(Long liniaId) {

    return lotRepository.findAll()
            .stream()
            .filter(l -> l.getLinies() != null
                    && l.getLinies().stream()
                            .anyMatch(lp -> lp.getId().equals(liniaId)))
            .map(this::toListDto)
            .collect(Collectors.toList());
}
    
}