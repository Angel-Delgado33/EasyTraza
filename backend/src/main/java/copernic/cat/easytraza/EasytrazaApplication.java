package copernic.cat.easytraza;

import copernic.cat.easytraza.entities.AlbaraClient;
import copernic.cat.easytraza.entities.AlbaraProveidor;
import copernic.cat.easytraza.entities.Client;
import copernic.cat.easytraza.entities.LiniaProduccio;
import copernic.cat.easytraza.entities.Lot;
import copernic.cat.easytraza.entities.MateriaPrima;
import copernic.cat.easytraza.entities.ProductoFinal;
import copernic.cat.easytraza.entities.Proveidor;
import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.enums.EstatAlbaraClient;
import copernic.cat.easytraza.enums.EstatLot;
import copernic.cat.easytraza.enums.UsuariRol;
import copernic.cat.easytraza.repository.AlbaraClientRepository;
import copernic.cat.easytraza.repository.AlbaraProveidorRepository;
import copernic.cat.easytraza.repository.ClientRepository;
import copernic.cat.easytraza.repository.LiniaProduccioRepository;
import copernic.cat.easytraza.repository.LotRepository;
import copernic.cat.easytraza.repository.MateriaPrimaRepository;
import copernic.cat.easytraza.repository.ProductoFinalRepository;
import copernic.cat.easytraza.repository.ProveidorRepository;
import copernic.cat.easytraza.repository.UsuariRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class EasytrazaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EasytrazaApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(
            UsuariRepository usuariRepo,
            ClientRepository clientRepo,
            ProveidorRepository proveidorRepo,
            MateriaPrimaRepository materiaRepo,
            ProductoFinalRepository productoRepo,
            AlbaraProveidorRepository albaraProvRepo,
            AlbaraClientRepository albaraClientRepo,
            LotRepository lotRepo,
            LiniaProduccioRepository liniaRepo,
            PasswordEncoder encoder
    ) {

        return args -> {

            if (usuariRepo.count() > 0) {
                return;
            }

            // =====================================================
            // USUARIOS
            // =====================================================

            Usuari admin = usuariRepo.save(new Usuari(
                    "Rafa Morante",
                    "admin@easytraza.com",
                    encoder.encode("1234"),
                    UsuariRol.ADMIN
            ));

            Usuari operari1 = usuariRepo.save(new Usuari(
                    "Ana López",
                    "ana@easytraza.com",
                    encoder.encode("1234"),
                    UsuariRol.TREBALLADOR
            ));

            Usuari operari2 = usuariRepo.save(new Usuari(
                    "Carlos Pérez",
                    "carlos@easytraza.com",
                    encoder.encode("1234"),
                    UsuariRol.TREBALLADOR
            ));

            // =====================================================
            // CLIENTES
            // =====================================================

            List<Client> clients = new ArrayList<>();

            Client c1 = new Client("Mercadona", "612345678", "mercadona@gmail.com", "Valencia", "Cliente prioritario");
            c1.setDocumentoFiscal("B12345678");

            Client c2 = new Client("Carrefour", "623456789", "carrefour@gmail.com", "Madrid", "Entrega semanal");
            c2.setDocumentoFiscal("A23456789");

            Client c3 = new Client("Consum", "634567890", "consum@gmail.com", "Barcelona", "Cliente habitual");
            c3.setDocumentoFiscal("C34567890");

            clients.add(clientRepo.save(c1));
            clients.add(clientRepo.save(c2));
            clients.add(clientRepo.save(c3));

            // =====================================================
            // PROVEEDORES
            // =====================================================

            List<Proveidor> proveidors = new ArrayList<>();

            for (int i = 1; i <= 6; i++) {

                Proveidor p = new Proveidor(
                        "Proveedor " + i,
                        "60000000" + i,
                        "proveedor" + i + "@gmail.com",
                        "Dirección proveedor " + i,
                        "Observaciones proveedor " + i
                );
                 p.setDocumentoFiscal("P1234567" + i);

                proveidors.add(proveidorRepo.save(p));
            }

            // =====================================================
            // MATERIAS PRIMAS
            // =====================================================

            List<MateriaPrima> materias = new ArrayList<>();

            for (int i = 1; i <= 20; i++) {

                MateriaPrima mp = new MateriaPrima(
                        "Materia Prima " + i,
                        "Descripción materia prima " + i
                );

                materias.add(materiaRepo.save(mp));
            }

            // =====================================================
            // PRODUCTOS FINALES
            // =====================================================

            List<ProductoFinal> productos = new ArrayList<>();

            for (int i = 1; i <= 10; i++) {

                ProductoFinal pf = new ProductoFinal(
                        "Producto Final " + i,
                        "Descripción producto final " + i
                );

                productos.add(productoRepo.save(pf));
            }

            // =====================================================
            // ALBARANES PROVEEDOR
            // 5 albaranes con mínimo 3 lotes
            // =====================================================

            List<Lot> todosLosLotes = new ArrayList<>();

            for (int i = 1; i <= 5; i++) {

                AlbaraProveidor albara = new AlbaraProveidor();

                albara.setNumeroAlbara("AP-2026-00" + i);
                albara.setDataEntrada(LocalDate.now().minusDays(i));
                albara.setProveidor(proveidors.get(i % proveidors.size()));
                albara.setCreatPer(admin);

                albara = albaraProvRepo.save(albara);

                List<Lot> lots = new ArrayList<>();

                for (int j = 1; j <= 3; j++) {

                    Lot lot = new Lot();

                    lot.setLoteCodigo("LOT-" + i + "-" + j);
                    lot.setMateriaPrima(materias.get((i + j) % materias.size()));
                    lot.setEstat(EstatLot.DISPONIBLE);
                    lot.setDataConsumPreferent(LocalDate.now().plusMonths(6));
                    lot.setQuantitat((10 * j) + " kg");
                    lot.setAlbara(albara);

                    lot = lotRepo.save(lot);

                    lots.add(lot);
                    todosLosLotes.add(lot);
                }

                albara.setLots(lots);

                albaraProvRepo.save(albara);
            }

            // =====================================================
            // ALBARANES CLIENTE
            // 5 albaranes con mínimo 5 líneas
            // =====================================================

            for (int i = 1; i <= 5; i++) {

                AlbaraClient albaraClient = new AlbaraClient();

                albaraClient.setClient(clients.get(i % clients.size()));
                albaraClient.setDataHora(LocalDateTime.now().minusDays(i));
                albaraClient.setDataEntrega(LocalDateTime.now().plusDays(i));
                albaraClient.setEstat(EstatAlbaraClient.PENDENT);

                albaraClient = albaraClientRepo.save(albaraClient);

                List<LiniaProduccio> linies = new ArrayList<>();

                for (int j = 1; j <= 5; j++) {

                    LiniaProduccio lp = new LiniaProduccio();

                    lp.setProductoFinal(productos.get((i + j) % productos.size()));
                    lp.setQuantitat(50 * j);
                    lp.setUsuari(operari1);

                    lp.setAlbaraClient(albaraClient);

                    List<Lot> lotsLinia = new ArrayList<>();

                    lotsLinia.add(todosLosLotes.get((i + j) % todosLosLotes.size()));

                    lp.setLots(lotsLinia);

                    lp = liniaRepo.save(lp);

                    linies.add(lp);
                }

                albaraClient.setLinies(linies);

                albaraClientRepo.save(albaraClient);
            }

            System.out.println("====================================");
            System.out.println("DATA INIT COMPLETADO");
            System.out.println("Admin ID 1 -> Rafa Morante");
            System.out.println("====================================");
        };
    }
}