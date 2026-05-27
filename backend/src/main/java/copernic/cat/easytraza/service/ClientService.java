/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.Client;
import copernic.cat.easytraza.repository.ClientRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la gestión de clientes.
 *
 * <p>
 * Actúa como capa intermedia entre el controlador y el repositorio,
 * encapsulando la lógica de acceso a datos relacionada con la entidad
 * {@link Client}.
 *
 * <p>
 * Proporciona operaciones básicas CRUD y métodos de búsqueda, incluyendo
 * coincidencia aproximada para textos provenientes de OCR.
 *
 * @author angel
 */
@Service
public class ClientService {

    private final ClientRepository repo;

    /**
     * Constructor del servicio.
     *
     * @param repo repositorio de clientes utilizado para acceso a datos
     */
    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    /**
     * Obtiene todos los clientes registrados en la base de datos.
     *
     * @return lista de {@link Client}
     */
    public List<Client> getAll() {
        return repo.findAll();
    }

    /**
     * Obtiene un cliente por su identificador.
     *
     * @param id identificador del cliente
     * @return cliente encontrado
     * @throws RuntimeException si no existe un cliente con el ID indicado
     */
    public Client getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    /**
     * Guarda o actualiza un cliente en la base de datos.
     *
     * @param c cliente a guardar
     * @return cliente persistido
     */
    public Client save(Client c) {
        return repo.save(c);
    }

    /**
     * Elimina un cliente por su identificador.
     *
     * @param id identificador del cliente a eliminar
     */
    public void delete(Long id) {
        repo.deleteById(id);
    }

    /**
     * Busca clientes por nombre usando coincidencia parcial e ignorando
     * mayúsculas.
     *
     * @param nombre nombre o fragmento del nombre del cliente
     * @return {@link Optional} con los clientes que coincidan
     */

    public Optional<Client> findByNombre(String nombre) {
        return repo.findByNombreIgnoreCaseContaining(nombre);
    }

    /**
     * Intenta encontrar el mejor cliente posible a partir de un texto OCR.
     *
     * <p>
     * Normaliza tanto el texto OCR como los nombres de los clientes y busca
     * coincidencias parciales en ambos sentidos.</p>
     *
     * @param nombreOCR texto obtenido por OCR (puede contener errores)
     * @return {@link Optional} con el cliente que mejor coincide
     */
    public Optional<Client> findBestMatch(String nombreOCR) {

        String nOCR = normalizar(nombreOCR);

        return repo.findAll().stream()
                .filter(c -> normalizar(c.getNombre()).contains(nOCR)
                || nOCR.contains(normalizar(c.getNombre())))
                .findFirst();
    }

    /**
     * Normaliza un texto para comparaciones:
     * <ul>
     * <li>Convierte a minúsculas</li>
     * <li>Elimina caracteres especiales</li>
     * <li>Reduce espacios múltiples</li>
     * </ul>
     *
     * @param s texto a normalizar
     * @return texto normalizado o cadena vacía si es null
     */
    private String normalizar(String s) {
        return s == null ? ""
                : s.toLowerCase()
                        .replaceAll("[^a-z0-9 ]", "")
                        .replaceAll("\\s+", " ")
                        .trim();
    }
}
