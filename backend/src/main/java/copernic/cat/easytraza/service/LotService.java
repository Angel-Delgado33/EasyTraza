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
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la gestión de lotes.
 *
 * <p>
 * Proporciona operaciones para consultar lotes, transformar entidades a DTOs y
 * gestionar cambios de estado con reglas de negocio específicas.
 *
 * <p>
 * Incluye lógica importante como:
 * <ul>
 * <li>Control de lotes abiertos por materia prima</li>
 * <li>Bloqueo de conflictos al abrir múltiples lotes</li>
 * <li>Cierre automático de lotes en caso de forzado</li>
 * <li>Transformación a DTO para listado</li>
 * </ul>
 *
 * @author angel
 */
@Service
public class LotService {
 private static final Logger log 
         = LoggerFactory.getLogger(LotService.class);

    @Autowired
    private LotRepository lotRepository;

    /**
     * Cambia el estado de un lote aplicando reglas de negocio.
     *
     * <p>
     * Reglas principales:
     * <ul>
     * <li>Solo puede existir un lote ABIERTO por materia prima</li>
     * <li>Si ya hay otro lote abierto:
     * <ul>
     * <li>Si no se fuerza el cierre → devuelve conflicto</li>
     * <li>Si se fuerza → cierra los lotes anteriores automáticamente</li>
     * </ul>
     * </li>
     * </ul>
     *
     * @param lotId identificador del lote a modificar
     * @param nouEstat nuevo estado del lote
     * @param forzarCierre indica si se deben cerrar otros lotes abiertos
     * @return respuesta indicando si hubo conflicto y mensaje asociado
     * @throws RuntimeException si el lote no existe
     */
    @Transactional
    public CambioEstadoResponse cambiarEstado(Long lotId, EstatLot nouEstat, boolean forzarCierre) {
log.info("Cambio de estado solicitado -> lotId={}, nuevoEstado={}, forzarCierre={}",
                lotId, nouEstat, forzarCierre);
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
                         log.debug("Lote cerrado automáticamente -> id={}", l.getLoteId());
                    }
                }
            }
        }

        // 🟢 actualizar lote actual
        lot.setEstat(nouEstat);
        lotRepository.save(lot);
log.info("Estado actualizado correctamente -> lotId={}, estado={}",
                lotId, nouEstat);
        return new CambioEstadoResponse(false, "OK");
    }

    /**
     * DTO de respuesta para el cambio de estado de un lote.
     *
     * <p>
     * Indica si hubo conflicto y un mensaje informativo.
     */
    public static class CambioEstadoResponse {

        public boolean conflicto;
        public String mensaje;

        public CambioEstadoResponse(boolean conflicto, String mensaje) {
            this.conflicto = conflicto;
            this.mensaje = mensaje;
        }
    }

    /**
     * Convierte una entidad {@link Lot} en un {@link LotListDto}.
     *
     * @param l entidad lote
     * @return DTO con información resumida del lote
     */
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

    /**
     * Obtiene todos los lotes del sistema en formato DTO.
     *
     * @return lista de {@link LotListDto}
     */
    public List<LotListDto> findAll() {
         log.debug("Obteniendo todos los lotes");
        return lotRepository.findAll()
                .stream()
                .map(this::toListDto)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todos los lotes asociados a una línea de producción.
     *
     * @param liniaId identificador de la línea de producción
     * @return lista de DTOs de lotes asociados
     */
    public List<LotListDto> findByLinia(Long liniaId) {
           log.debug("Buscando lotes por liniaId={}", liniaId);


        return lotRepository.findAll()
                .stream()
                .filter(l -> l.getLinies() != null
                && l.getLinies().stream()
                        .anyMatch(lp -> lp.getId().equals(liniaId)))
                .map(this::toListDto)
                .collect(Collectors.toList());
    }

}
