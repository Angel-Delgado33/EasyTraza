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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Servicio encargado de la gestión de albaranes de proveedor.
 *
 * Permite crear, actualizar, consultar y eliminar albaranes, así como gestionar
 * los lotes asociados a cada albarán.
 *
 * Además, asigna automáticamente el usuario autenticado como creador del
 * albarán.
 */
@Service
public class AlbaraProveidorService {

    private static final Logger logger
            = LoggerFactory.getLogger(AlbaraProveidorService.class);

    @Autowired
    private ProveidorRepository proveidorRepository;

    @Autowired
    private MateriaPrimaRepository materiaPrimaRepository;

    @Autowired
    private AlbaraProveidorRepository albaraRepo;
    @Autowired
    private UsuariRepository usuariRepository;

    /**
     * Crea un nuevo albarán de proveedor junto con sus lotes asociados.
     *
     * El usuario autenticado se asigna automáticamente como creador. Si no se
     * especifica el estado del lote, se asigna {@link EstatLot#DISPONIBLE}.
     *
     * @param dto datos del albarán de proveedor a crear
     */
    @Transactional
    public void crearAlbara(AlbaraProveidorDto dto) {
        logger.info("Creando albarán de proveedor {}", dto.getNumeroAlbara());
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
        logger.info("Albarán de proveedor creado correctamente {}", dto.getNumeroAlbara());
        albaraRepo.save(albara);
    }

    /**
     * Actualiza un albarán de proveedor existente.
     *
     * Permite actualizar datos generales del albarán y gestionar la creación o
     * actualización de los lotes asociados.
     *
     * Los lotes existentes se actualizan y los nuevos se crean automáticamente.
     *
     * @param id identificador del albarán
     * @param dto datos actualizados del albarán
     */
    @Transactional
    public void update(Long id, AlbaraProveidorDto dto) {
        logger.info("Actualizando albarán de proveedor id {}", id);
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

        albara.getLots().clear();
        albara.getLots().addAll(resultado);

        albaraRepo.save(albara);
        logger.info("Albarán de proveedor actualizado correctamente id {}", id);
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

    /**
     * Obtiene todos los albaranes de proveedor.
     *
     * @return lista de DTOs
     */
    public List<AlbaraProveidorDto> findAll() {
        logger.info("Listado de albaranes de proveedor solicitado");
        return albaraRepo.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    /**
     * Obtiene un albarán por su ID.
     *
     * @param id identificador del albarán
     * @return DTO del albarán
     */
    public AlbaraProveidorDto findById(Long id) {
        logger.info("Consulta de albarán proveedor id {}", id);
        AlbaraProveidor albara = albaraRepo.findById(id)
                .orElseThrow();

        return toDto(albara);
    }

    /**
     * Convierte un albarán de proveedor a DTO.
     *
     * @param a entidad albarán
     * @return DTO con los datos del albarán
     */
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

    /**
     * Elimina un albarán de proveedor.
     *
     * @param id identificador del albarán a eliminar
     */
    @Transactional
    public void delete(Long id) {
        logger.warn("Eliminación de albarán proveedor id {}", id);
        albaraRepo.deleteById(id);
        logger.info("Albarán proveedor eliminado id {}", id);
    }

    /**
     * Obtiene el usuario autenticado actualmente.
     *
     * @return entidad Usuario logueado
     * @throws RuntimeException si no se encuentra el usuario
     */
    private Usuari getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
        logger.debug("Obteniendo usuario actual {}", email);
        return usuariRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}
