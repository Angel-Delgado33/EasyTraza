/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.AlbaraProveidorDto;
import copernic.cat.easytraza.dtos.LotDto;
import copernic.cat.easytraza.service.AlbaranParserService;
import copernic.cat.easytraza.service.MateriaPrimaService;
import copernic.cat.easytraza.service.OcrService;
import copernic.cat.easytraza.service.ProveidorService;
import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Controlador REST encargado del procesamiento OCR de albaranes.
 *
 * <p>
 * Permite subir imágenes de albaranes de proveedor, extraer el texto mediante
 * OCR y transformarlo en estructuras de datos estructuradas
 * ({@link AlbaraProveidorDto}).</p>
 *
 * <p>
 * También realiza procesos de enriquecimiento de datos, como:
 * <ul>
 * <li>Identificación automática de proveedores existentes</li>
 * <li>Reconocimiento de materias primas asociadas a los lotes</li>
 * </ul>
 * </p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/ocr</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/ocr")
public class OcrController {

    private static final Logger logger
            = LoggerFactory.getLogger(OcrController.class);

    @Autowired
    private OcrService ocrService;

    @Autowired
    private MateriaPrimaService materiaPrimaService;

    @Autowired
    private AlbaranParserService albaranParserService;

    @Autowired
    private ProveidorService proveidorService;

    /**
     * Procesa un albarán de proveedor mediante OCR.
     *
     * <p>
     * Recibe un archivo de imagen, extrae el texto con OCR y lo convierte en un
     * DTO estructurado de albarán de proveedor.</p>
     *
     * <p>
     * Durante el proceso:
     * <ul>
     * <li>Se detecta automáticamente el proveedor</li>
     * <li>Se relacionan materias primas con la base de datos</li>
     * </ul>
     * </p>
     *
     * @param file archivo de imagen del albarán
     * @return DTO con la información del albarán procesado
     * @throws Exception si ocurre un error durante el procesamiento OCR
     */
    @PostMapping("/albaran/parse")
    public AlbaraProveidorDto parseAlbaran(@RequestParam("file") MultipartFile file) throws Exception {

        logger.info("Solicitud OCR recibida para procesar albarán");

        File temp = File.createTempFile("ocr-", ".png");
        logger.debug("Archivo temporal creado: {}", temp.getAbsolutePath());
        file.transferTo(temp);
        logger.info("Imagen transferida correctamente al archivo temporal");

        String text = ocrService.extraerTexto(temp);
        logger.info("Texto extraído correctamente mediante OCR");
        AlbaraProveidorDto dto = albaranParserService.parse(text);
        logger.info("Texto parseado a DTO de albarán de proveedor");

        // PROVEEDOR
        if (dto.getProveidorNom() != null) {
            logger.info("Intentando resolver proveedor: {}", dto.getProveidorNom());
            proveidorService.findBestMatch(dto.getProveidorNom())
                    .ifPresent(p -> {
                        dto.setProveidorId(p.getId());
                        dto.setProveidorNom(p.getNombre());
                    });
            logger.info("Proveedor procesado correctamente");
        }

        // MATERIAS PRIMAS
        for (LotDto lot : dto.getLots()) {

            if (lot.getMateriaPrimaNombre() != null) {
                logger.debug(
                        "Buscando materia prima para lote: {}",
                        lot.getMateriaPrimaNombre()
                );

                materiaPrimaService.findBestMatch(lot.getMateriaPrimaNombre())
                        .ifPresent(m -> {
                            lot.setMateriaPrimaId(m.getId());
                            lot.setMateriaPrimaNombre(m.getNombre());
                        });
            }
        }
        logger.info("Procesamiento OCR finalizado correctamente");

        return dto;
    }

    // =========================
    // 🧼 NORMALIZADOR CENTRAL
    // =========================
    /**
     * Normaliza un texto eliminando caracteres especiales y espacios
     * redundantes.
     *
     * @param s texto a normalizar
     * @return texto normalizado en minúsculas
     */
    private String normalizar(String s) {
        return s == null ? null
                : s.toLowerCase()
                        .replaceAll("[^a-z0-9 ]", "")
                        .replaceAll("\\s+", " ")
                        .trim();
    }
}
