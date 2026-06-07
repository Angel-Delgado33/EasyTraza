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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Servicio encargado de la gestión de líneas de producción.
 *
 * <p>
 * Gestiona la creación, actualización, eliminación y consulta de líneas de
 * producción, así como la relación con albaranes de cliente, productos finales,
 * usuarios y lotes.
 *
 * <p>
 * Incluye lógica de negocio importante como:
 * <ul>
 * <li>Validación de estado del albarán</li>
 * <li>Asignación automática de lotes abiertos</li>
 * <li>Control de cantidades válidas</li>
 * <li>Mantenimiento de relaciones bidireccionales</li>
 * </ul>
 *
 * <p>
 * La clase está marcada como {@link jakarta.transaction.Transactional} para
 * garantizar la consistencia de las operaciones de base de datos.
 *
 * @author angel
 */
@Service
@Transactional
public class LiniaProduccioService {

    private static final Logger log
            = LoggerFactory.getLogger(LiniaProduccioService.class);

    private final LiniaProduccioRepository liniaRepo;
    private final AlbaraClientRepository albaraRepo;
    private final ProductoFinalRepository productoRepo;
    private final UsuariRepository usuariRepo;
    private final LotRepository lotRepo;

    /**
     * Constructor del servicio con inyección de repositorios.
     *
     * @param liniaRepo repositorio de líneas de producción
     * @param albaraRepo repositorio de albaranes de cliente
     * @param productoRepo repositorio de productos finales
     * @param usuariRepo repositorio de usuarios
     * @param lotRepo repositorio de lotes
     */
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
    /**
     * Obtiene todas las líneas de producción registradas.
     *
     * @return lista de {@link LiniaProduccio}
     */
    public List<LiniaProduccio> findAll() {
        log.info("Obteniendo todas las líneas de producción");
        return liniaRepo.findAll();
    }

    // =========================
    // GET BY ID
    // =========================
    /**
     * Obtiene una línea de producción por su identificador.
     *
     * @param id identificador de la línea
     * @return línea de producción encontrada
     * @throws RuntimeException si no existe la línea
     */
    public LiniaProduccio findById(Long id) {
        log.info("Buscando línea de producción ID: {}", id);
        return liniaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Línia no trobada"));
    }

    // =========================
    // CREATE LINIA
    // =========================
    /**
     * Crea una nueva línea de producción asociada a un albarán de cliente.
     *
     * <p>
     * Validaciones realizadas:
     * <ul>
     * <li>El albarán debe existir</li>
     * <li>No puede estar en estado LLIURAT</li>
     * <li>La cantidad debe ser mayor que 0</li>
     * <li>Debe existir un producto final válido</li>
     * <li>Debe existir un usuario válido</li>
     * <li>Deben existir lotes abiertos disponibles</li>
     * </ul>
     *
     * <p>
     * Además, asigna automáticamente todos los lotes abiertos a la nueva línea
     * de producción.
     *
     * @param albaraId identificador del albarán de cliente
     * @param dto datos de la línea de producción
     * @return línea de producción creada
     * @throws RuntimeException si alguna validación falla
     */
    @Transactional
    public LiniaProduccio create(Long albaraId, LiniaProduccioDTO dto) {
        log.info("Creando línea de producción para albarán ID: {}", albaraId);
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
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "No hay lotes abiertos disponibles"
            );
        }

        // 🔥 IMPORTANTE: inicializar colección
        List<Lot> lots = new ArrayList<>();

        for (Lot lot : lotsAbiertos) {
            lots.add(lot);
            lot.getLinies().add(linia); // mantener consistencia bidireccional
        }

        linia.setLots(lots);

        albara.addLinia(linia);
        log.info("Línea creada correctamente para albarán ID: {}", albaraId);
        return liniaRepo.save(linia);
    }

    // =========================
    // UPDATE LINIA
    // =========================
    /**
     * Actualiza una línea de producción existente.
     *
     * <p>
     * No permite modificaciones si el albarán está en estado LLIURAT.
     *
     * @param id identificador de la línea
     * @param productoId nuevo producto final
     * @param usuariId nuevo usuario asignado
     * @param quantitat nueva cantidad
     * @return línea de producción actualizada
     * @throws RuntimeException si la línea no existe o las validaciones fallan
     */
    public LiniaProduccio update(Long id, Long productoId, Long usuariId, int quantitat) {
        log.info("Actualizando línea ID: {}", id);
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
        log.info("Línea actualizada correctamente ID: {}", id);
        return liniaRepo.save(existing);
    }

    // =========================
    // DELETE LINIA
    // =========================
    /**
     * Elimina una línea de producción.
     *
     * <p>
     * No permite eliminar líneas asociadas a albaranes en estado LLIURAT.
     *
     * @param id identificador de la línea a eliminar
     * @throws RuntimeException si la línea no existe o está bloqueada
     */
    public void delete(Long id) {
        log.info("Eliminando línea ID: {}", id);
        LiniaProduccio linia = findById(id);

        AlbaraClient albara = linia.getAlbaraClient();

        if (albara != null
                && albara.getEstat() != null
                && albara.getEstat().name().equals("LLIURAT")) {
            throw new RuntimeException("No es pot eliminar línia d'albarà lliurat");
        }

        liniaRepo.delete(linia);
        log.info("Línea eliminada correctamente ID: {}", id);
    }

    /**
     * Asigna todos los lotes abiertos a una línea de producción.
     *
     * @param linia línea de producción
     * @return línea con los lotes asignados
     * @throws RuntimeException si no hay lotes abiertos
     */
    public LiniaProduccio asignarLotsAbiertos(LiniaProduccio linia) {
        log.info("Asignando lotes abiertos a línea");

        List<Lot> lots = lotRepo.findByEstat(EstatLot.ABIERTO);

        if (lots.isEmpty()) {
    throw new ResponseStatusException(
        HttpStatus.CONFLICT,
        "No hay lotes abiertos disponibles"
    );
}

        linia.setLots(new ArrayList<>(lots));
        log.debug("Se asignaron {} lotes a la línea", lots.size());
        for (Lot lot : lots) {
            lot.getLinies().add(linia);
        }

        return linia;
    }

    /**
     * Busca todas las líneas de producción que contienen un lote específico.
     *
     * @param lotId identificador del lote
     * @return lista de líneas de producción asociadas al lote
     */
    public List<LiniaProduccio> findByLot(Long lotId) {
        log.info("Buscando líneas por lote ID: {}", lotId);

        return findAll()
                .stream()
                .filter(l
                        -> l.getLots() != null
                && l.getLots().stream()
                        .anyMatch(lot -> lot.getLoteId().equals(lotId))
                )
                .toList();
    }
}
