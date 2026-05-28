/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.MateriaPrima;
import copernic.cat.easytraza.repository.MateriaPrimaRepository;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Servicio encargado de la gestión de materias primas.
 *
 * <p>
 * Proporciona operaciones CRUD y lógica de validación para la entidad
 * {@link MateriaPrima}, incluyendo control de duplicados y búsqueda aproximada
 * para coincidencias provenientes de OCR.
 *
 * <p>
 * Incluye reglas de negocio como:
 * <ul>
 * <li>Validación de nombre obligatorio</li>
 * <li>Prevención de duplicados por nombre</li>
 * <li>Búsqueda flexible de coincidencias (OCR / texto aproximado)</li>
 * </ul>
 *
 * @author angel
 */
@Service
public class MateriaPrimaService {
    
     private static final Logger log 
             = LoggerFactory.getLogger(MateriaPrimaService.class);

    private final MateriaPrimaRepository repo;

    /**
     * Constructor del servicio.
     *
     * @param repo repositorio de materias primas
     */
    public MateriaPrimaService(MateriaPrimaRepository repo) {
        this.repo = repo;
    }

    /**
     * Obtiene todas las materias primas registradas.
     *
     * @return lista de {@link MateriaPrima}
     */
    public List<MateriaPrima> getAll() {
        log.debug("Obteniendo todas las materias primas");
        return repo.findAll();
    }

    /**
     * Crea o actualiza una materia prima con validaciones de negocio.
     *
     * <p>
     * Validaciones:
     * <ul>
     * <li>El nombre no puede ser nulo ni vacío</li>
     * <li>No puede existir otra materia prima con el mismo nombre</li>
     * </ul>
     *
     * @param m entidad materia prima a guardar
     * @return materia prima guardada
     * @throws ResponseStatusException si el nombre es inválido o duplicado
     */
    public MateriaPrima save(MateriaPrima m) {
          log.info("Guardando materia prima -> nombre={}, id={}", m.getNombre(), m.getId());

        if (m.getNombre() == null || m.getNombre().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "EMPTY_NAME"
            );
        }

        Optional<MateriaPrima> existing = repo.findByNombre(m.getNombre());

        if (existing.isPresent()) {
            if (m.getId() == null || !existing.get().getId().equals(m.getId())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "DUPLICATE_NAME"
                );

            }
        }
 log.info("Materia prima guardada correctamente -> id={}", m.getId());
        return repo.save(m);
    }

    /**
     * Elimina una materia prima por su identificador.
     *
     * @param id identificador de la materia prima
     */
    public void delete(Long id) {
          log.warn("Eliminando materia prima -> id={}", id);
        repo.deleteById(id);
        log.info("Materia prima eliminada -> id={}", id);
    }

    /**
     * Busca materias primas por coincidencia parcial del nombre ignorando
     * mayúsculas/minúsculas.
     *
     * @param nombre texto o fragmento del nombre
     * @return {@link Optional} con coincidencia si existe
     */
    public Optional<MateriaPrima> findByNombre(String nombre) {
           log.debug("Buscando materia prima por nombre -> {}", nombre);

        return repo.findByNombreIgnoreCaseContaining(nombre);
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

    /**
     * Intenta encontrar la mejor coincidencia de materia prima a partir de un
     * texto OCR.
     *
     * <p>
     * Compara usando coincidencia exacta y parcial en ambos sentidos tras
     * normalizar los textos.
     *
     * @param nombreOCR texto obtenido por OCR
     * @return {@link Optional} con la mejor coincidencia encontrada
     */
    public Optional<MateriaPrima> findBestMatch(String nombreOCR) {
log.debug("Buscando mejor coincidencia OCR -> {}", nombreOCR);
        String normalizadoOCR = normalizar(nombreOCR);

        return repo.findAll().stream()
                .filter(m -> normalizar(m.getNombre()).equals(normalizadoOCR)
                || normalizar(m.getNombre()).contains(normalizadoOCR)
                || normalizadoOCR.contains(normalizar(m.getNombre())))
                .findFirst();
    }
}
