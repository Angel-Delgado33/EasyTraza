/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.entities.Proveidor;
import copernic.cat.easytraza.repository.ProveidorRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la gestión de proveedores.
 *
 * <p>
 * Proporciona operaciones CRUD básicas sobre la entidad {@link Proveidor} y
 * métodos de búsqueda por nombre, incluyendo coincidencia aproximada para
 * OCR.</p>
 *
 * <p>
 * Incluye lógica de normalización para mejorar la comparación de textos
 * provenientes de sistemas externos como OCR.</p>
 *
 * @author angel
 */
@Service
public class ProveidorService {

    private final ProveidorRepository repo;

    /**
     * Constructor del servicio.
     *
     * @param repo repositorio de proveedores
     */
    public ProveidorService(ProveidorRepository repo) {
        this.repo = repo;
    }

    /**
     * Obtiene todos los proveedores registrados.
     *
     * @return lista de {@link Proveidor}
     */
    public List<Proveidor> getAll() {
        return repo.findAll();
    }

    /**
     * Guarda un proveedor en la base de datos.
     *
     * @param p entidad proveedor
     * @return proveedor guardado
     */
    public Proveidor save(Proveidor p) {
        return repo.save(p);
    }

    /**
     * Elimina un proveedor por su identificador.
     *
     * @param id identificador del proveedor
     */
    public void delete(Long id) {
        repo.deleteById(id);
    }

    /**
     * Busca proveedores por coincidencia parcial de nombre ignorando
     * mayúsculas/minúsculas.
     *
     * @param nombre texto o fragmento del nombre
     * @return {@link Optional} con coincidencia si existe
     */
    public Optional<Proveidor> findByNombre(String nombre) {
        return repo.findByNombreIgnoreCaseContaining(nombre);
    }

    /**
     * Intenta encontrar el proveedor más parecido a un texto OCR.
     *
     * <p>
     * Normaliza ambos textos (OCR y nombres en BD) y busca coincidencias
     * parciales en ambos sentidos.</p>
     *
     * @param nombreOCR texto obtenido por OCR
     * @return {@link Optional} con el proveedor que mejor coincide
     */
    public Optional<Proveidor> findBestMatch(String nombreOCR) {

        String nOCR = normalizar(nombreOCR);

        return repo.findAll().stream()
                .filter(p -> normalizar(p.getNombre()).contains(nOCR)
                || nOCR.contains(normalizar(p.getNombre())))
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
