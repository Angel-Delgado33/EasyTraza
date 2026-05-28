/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.ProductoFinal;
import copernic.cat.easytraza.repository.ProductoFinalRepository;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Servicio encargado de la gestión de productos finales.
 *
 * <p>
 * Proporciona operaciones CRUD básicas sobre la entidad {@link ProductoFinal},
 * incluyendo validaciones de negocio para evitar datos inconsistentes.</p>
 *
 * <p>
 * Reglas implementadas:
 * <ul>
 * <li>El nombre del producto es obligatorio</li>
 * <li>No se permiten duplicados por nombre</li>
 * </ul>
 *
 * @author angel
 */
@Service
public class ProductoFinalService {

    private static final Logger log
            = LoggerFactory.getLogger(ProductoFinalService.class);

    private final ProductoFinalRepository repo;

    /**
     * Constructor del servicio.
     *
     * @param repo repositorio de productos finales
     */
    public ProductoFinalService(ProductoFinalRepository repo) {
        this.repo = repo;
    }

    /**
     * Obtiene todos los productos finales registrados.
     *
     * @return lista de {@link ProductoFinal}
     */
    public List<ProductoFinal> getAll() {
        log.debug("Obteniendo todos los productos finales");
        return repo.findAll();
    }

    /**
     * Crea o actualiza un producto final con validaciones de negocio.
     *
     * <p>
     * Validaciones:
     * <ul>
     * <li>El nombre no puede ser nulo ni vacío</li>
     * <li>No puede existir otro producto final con el mismo nombre</li>
     * </ul>
     *
     * @param p entidad producto final a guardar
     * @return producto final guardado
     * @throws ResponseStatusException si el nombre es inválido o duplicado
     */
    public ProductoFinal save(ProductoFinal p) {
        log.info("Guardando producto final -> nombre={}, id={}", p.getNombre(), p.getId());

        if (p.getNombre() == null || p.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "EMPTY_NAME");
        }

        Optional<ProductoFinal> existing = repo.findByNombre(p.getNombre());

        if (existing.isPresent()) {
            if (p.getId() == null || !existing.get().getId().equals(p.getId())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "DUPLICATE_NAME");
            }
        }
        log.info("Producto final guardado correctamente -> id={}", p.getId());

        return repo.save(p);
    }

    /**
     * Elimina un producto final por su identificador.
     *
     * @param id identificador del producto final
     */
    public void delete(Long id) {
        log.warn("Eliminando producto final -> id={}", id);

        repo.deleteById(id);
        log.info("Producto final eliminado -> id={}", id);
    }
}
