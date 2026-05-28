/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.AlbaraClientDTO;
import copernic.cat.easytraza.dtos.LiniaProduccioDTO;
import copernic.cat.easytraza.entities.AlbaraClient;
import copernic.cat.easytraza.entities.LiniaProduccio;
import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.enums.EstatAlbaraClient;
import copernic.cat.easytraza.repository.AlbaraClientRepository;
import copernic.cat.easytraza.repository.ClientRepository;
import copernic.cat.easytraza.repository.ProductoFinalRepository;
import copernic.cat.easytraza.repository.UsuariRepository;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la gestión de albaranes de cliente.
 *
 * <p>
 * Contiene la lógica de negocio para crear, actualizar, eliminar y modificar el
 * estado de los albaranes, así como la asignación automática de líneas de
 * producción y lotes.</p>
 *
 * <p>
 * Este servicio actúa como capa intermedia entre los controladores REST y los
 * repositorios, garantizando consistencia de datos y reglas de negocio.</p>
 *
 * <p>
 * Responsabilidades principales:
 * <ul>
 * <li>Crear y actualizar albaranes de cliente a partir de DTOs</li>
 * <li>Asignar automáticamente lotes disponibles a las líneas de producción</li>
 * <li>Controlar estados del albarán (PENDENT, LLIURAT)</li>
 * <li>Gestionar fecha de entrega</li>
 * <li>Validar restricciones de edición y eliminación</li>
 * </ul>
 * </p>
 *
 * @author angel
 */
@Service
@Transactional
public class AlbaraClientService {
    private static final Logger logger =
            LoggerFactory.getLogger(AlbaraClientService.class);
    
    private final AlbaraClientRepository repo;
    private final ClientRepository clientRepo;
    private final ProductoFinalRepository productoRepo;
    private final UsuariRepository usuariRepo;
    private final LiniaProduccioService liniaService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param repo repositorio de albaranes de cliente
     * @param clientRepo repositorio de clientes
     * @param productoRepo repositorio de productos finales
     * @param usuariRepo repositorio de usuarios
     * @param liniaService servicio de líneas de producción
     */
    public AlbaraClientService(
            AlbaraClientRepository repo,
            ClientRepository clientRepo,
            ProductoFinalRepository productoRepo,
            UsuariRepository usuariRepo,
            LiniaProduccioService liniaService
    ) {
        this.repo = repo;
        this.clientRepo = clientRepo;
        this.productoRepo = productoRepo;
        this.usuariRepo = usuariRepo;
        this.liniaService = liniaService;
    }

    /**
     * Crea un nuevo albarán de cliente a partir de un DTO.
     *
     * <p>
     * Asigna cliente, usuario creador, líneas de producción y lotes
     * disponibles.</p>
     *
     * @param dto datos del albarán a crear
     * @return albarán creado y persistido
     * @throws RuntimeException si faltan datos obligatorios o entidades
     * relacionadas
     */
    public AlbaraClient create(AlbaraClientDTO dto) {
 logger.info("Creando albarán de cliente");
        AlbaraClient albara = new AlbaraClient();

        albara.setClient(
                clientRepo.findById(dto.getClientId())
                        .orElseThrow(() -> new RuntimeException("Cliente no encontrado"))
        );

        albara.setDataHora(dto.getDataHora());
        albara.setEstat(
                dto.getEstat() != null ? dto.getEstat() : EstatAlbaraClient.PENDENT
        );
        if (albara.getEstat() == EstatAlbaraClient.LLIURAT) {
            albara.setDataEntrega(LocalDateTime.now());
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Usuari usuariLogueado = usuariRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (dto.getLinies() == null || dto.getLinies().isEmpty()) {
             logger.warn("Intento de crear albarán sin líneas");
            throw new RuntimeException("Debe tener líneas");
        }

        List<LiniaProduccio> lineas = new ArrayList<>();

        for (LiniaProduccioDTO l : dto.getLinies()) {

            LiniaProduccio linia = new LiniaProduccio();

            linia.setProductoFinal(
                    productoRepo.findById(l.getProductoFinalId())
                            .orElseThrow(() -> new RuntimeException("Producto no encontrado"))
            );

            linia.setQuantitat(l.getQuantitat());

           
            Usuari usuari = (l.getUsuariId() != null)
                    ? usuariRepo.findById(l.getUsuariId())
                            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"))
                    : usuariLogueado;

            linia.setUsuari(usuari);

            linia = liniaService.asignarLotsAbiertos(linia);

            linia.setAlbaraClient(albara);

            lineas.add(linia);
        }

        albara.setLinies(lineas);
 logger.info("Albarán de cliente creado correctamente");
        return repo.save(albara);
    }

    /**
     * Actualiza un albarán existente.
     *
     * <p>
     * No permite modificar albaranes ya entregados.</p>
     *
     * @param id identificador del albarán
     * @param dto datos actualizados
     * @return albarán actualizado
     * @throws RuntimeException si el albarán no existe o ya está entregado
     */
    public AlbaraClient update(Long id, AlbaraClientDTO dto) {
        
        logger.info("Actualizando albarán de cliente id {}", id);

        AlbaraClient albara = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No encontrado"));

        if (albara.getEstat() == EstatAlbaraClient.LLIURAT) {
             logger.warn("Intento de editar albarán ya entregado id {}", id);
            throw new RuntimeException("No se puede editar un albarán entregado");
        }

        albara.setClient(
                clientRepo.findById(dto.getClientId())
                        .orElseThrow(() -> new RuntimeException("Cliente no encontrado"))
        );

        albara.getLinies().clear();

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Usuari usuariLogueado = usuariRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        List<LiniaProduccio> lineas = new ArrayList<>();

        for (LiniaProduccioDTO l : dto.getLinies()) {

            LiniaProduccio linia = new LiniaProduccio();

            linia.setProductoFinal(
                    productoRepo.findById(l.getProductoFinalId())
                            .orElseThrow(() -> new RuntimeException("Producto no encontrado"))
            );

            linia.setQuantitat(l.getQuantitat());

            
            Usuari usuari = (l.getUsuariId() != null)
                    ? usuariRepo.findById(l.getUsuariId())
                            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"))
                    : usuariLogueado;

            linia.setUsuari(usuari);

            linia = liniaService.asignarLotsAbiertos(linia);

            linia.setAlbaraClient(albara);

            lineas.add(linia);
        }

        albara.setLinies(lineas);

        // actualizar estado
        albara.setEstat(
                dto.getEstat() != null
                ? dto.getEstat()
                : EstatAlbaraClient.PENDENT
        );

//  fecha entrega
        if (albara.getEstat() == EstatAlbaraClient.LLIURAT
                && albara.getDataEntrega() == null) {

            albara.setDataEntrega(LocalDateTime.now());
        }
 logger.info("Albarán actualizado correctamente id {}", id);
        return repo.save(albara);
    }

    /**
     * Obtiene todos los albaranes de cliente.
     *
     * @return lista de albaranes
     */
    public List<AlbaraClient> findAll() {
         logger.info("Listado de albaranes de cliente solicitado");
        return repo.findAll();
    }

    /**
     * Busca un albarán por su ID.
     *
     * @param id identificador del albarán
     * @return albarán encontrado
     * @throws RuntimeException si no existe
     */
    public AlbaraClient findById(Long id) {
        logger.info("Consulta de albarán id {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No encontrado"));
    }

    /**
     * Elimina un albarán si no está entregado.
     *
     * @param id identificador del albarán
     * @throws RuntimeException si el albarán está entregado
     */
    public void delete(Long id) {
 logger.warn("Solicitud de eliminación de albarán id {}", id);
        AlbaraClient a = findById(id);

        if (a.getEstat() == EstatAlbaraClient.LLIURAT) {
            throw new RuntimeException("No se puede eliminar un albarán entregado");
        }
  logger.info("Albarán eliminado correctamente id {}", id);
        repo.deleteById(id);
    }

    /**
     * Marca un albarán como entregado y registra la fecha de entrega.
     *
     * @param id identificador del albarán
     * @return albarán actualizado
     */
    public AlbaraClient entregar(Long id) {
         logger.info("Marcando albarán como entregado id {}", id);
        AlbaraClient a = findById(id);
        a.setEstat(EstatAlbaraClient.LLIURAT);
        a.setDataEntrega(LocalDateTime.now());
        return repo.save(a);
    }

    /**
     * Cambia el estado de un albarán respetando las reglas de negocio.
     *
     * @param id identificador del albarán
     * @param estat nuevo estado
     * @return albarán actualizado
     */
    public AlbaraClient cambiarEstat(Long id, EstatAlbaraClient estat) {
          logger.info("Cambio de estado de albarán id {} a {}", id, estat);

        AlbaraClient albara = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No encontrado"));

        // 🚫 si ya está entregado no se puede tocar nada
        if (albara.getEstat() == EstatAlbaraClient.LLIURAT) {
            logger.warn("Intento de cambiar estado de albarán ya entregado id {}", id);
            throw new RuntimeException("No se puede modificar un albarán entregado");
        }

        // 🔥 si pasa a LLIURAT → guardar fecha de entrega
        if (estat == EstatAlbaraClient.LLIURAT && albara.getDataEntrega() == null) {
            albara.setDataEntrega(LocalDateTime.now());
        }

        albara.setEstat(estat);

        return repo.save(albara);
    }
}
