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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

/**
 *
 * @author angel
 */
@Service
@Transactional
public class AlbaraClientService {

    private final AlbaraClientRepository repo;
    private final ClientRepository clientRepo;
    private final ProductoFinalRepository productoRepo;
    private final UsuariRepository usuariRepo;
    private final LiniaProduccioService liniaService;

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

    // ========================= CREATE =========================
    public AlbaraClient create(AlbaraClientDTO dto) {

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

            // 🔥 FIX REAL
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

        return repo.save(albara);
    }

    // ========================= UPDATE =========================
    public AlbaraClient update(Long id, AlbaraClientDTO dto) {

        AlbaraClient albara = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No encontrado"));

        if (albara.getEstat() == EstatAlbaraClient.LLIURAT) {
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

            // 🔥 FIX REAL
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

        // 🔥 actualizar estado
        albara.setEstat(
                dto.getEstat() != null
                ? dto.getEstat()
                : EstatAlbaraClient.PENDENT
        );

// 🔥 fecha entrega
        if (albara.getEstat() == EstatAlbaraClient.LLIURAT
                && albara.getDataEntrega() == null) {

            albara.setDataEntrega(LocalDateTime.now());
        }

        return repo.save(albara);
    }

    // =========================
    public List<AlbaraClient> findAll() {
        return repo.findAll();
    }

    public AlbaraClient findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No encontrado"));
    }

    public void delete(Long id) {

        AlbaraClient a = findById(id);

        if (a.getEstat() == EstatAlbaraClient.LLIURAT) {
            throw new RuntimeException("No se puede eliminar un albarán entregado");
        }

        repo.deleteById(id);
    }

    public AlbaraClient entregar(Long id) {
        AlbaraClient a = findById(id);
        a.setEstat(EstatAlbaraClient.LLIURAT);
        a.setDataEntrega(LocalDateTime.now());
        return repo.save(a);
    }

    public AlbaraClient cambiarEstat(Long id, EstatAlbaraClient estat) {

        AlbaraClient albara = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No encontrado"));

        // 🚫 si ya está entregado no se puede tocar nada
        if (albara.getEstat() == EstatAlbaraClient.LLIURAT) {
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
