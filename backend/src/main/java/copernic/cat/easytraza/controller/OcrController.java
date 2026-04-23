/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.AlbaraProveidorDto;
import copernic.cat.easytraza.dtos.LotDto;
import copernic.cat.easytraza.entities.Proveidor;
import copernic.cat.easytraza.service.AlbaranParserService;
import copernic.cat.easytraza.service.MateriaPrimaService;
import copernic.cat.easytraza.service.OcrService;
import copernic.cat.easytraza.service.ProveidorService;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/ocr")
public class OcrController {

    @Autowired
    private OcrService ocrService;

    @Autowired
    private MateriaPrimaService materiaPrimaService;

    @Autowired
    private AlbaranParserService albaranParserService;

    @Autowired
    private ProveidorService proveidorService;

    @PostMapping("/albaran/parse")
    public AlbaraProveidorDto parseAlbaran(@RequestParam("file") MultipartFile file) throws Exception {

        File temp = File.createTempFile("ocr-", ".png");
        file.transferTo(temp);

        String text = ocrService.extraerTexto(temp);

        AlbaraProveidorDto dto = albaranParserService.parse(text);

        // PROVEEDOR
        if (dto.getProveidorNom() != null) {
            proveidorService.findBestMatch(dto.getProveidorNom())
                    .ifPresent(p -> {
                        dto.setProveidorId(p.getId());
                        dto.setProveidorNom(p.getNombre());
                    });
        }

        // MATERIAS PRIMAS
        for (LotDto lot : dto.getLots()) {

            if (lot.getMateriaPrimaNombre() != null) {

                materiaPrimaService.findBestMatch(lot.getMateriaPrimaNombre())
                        .ifPresent(m -> {
                            lot.setMateriaPrimaId(m.getId());
                            lot.setMateriaPrimaNombre(m.getNombre());
                        });
            }
        }

        return dto;
    }

    // =========================
    // 🧼 NORMALIZADOR CENTRAL
    // =========================
    private String normalizar(String s) {
        return s == null ? null
                : s.toLowerCase()
                        .replaceAll("[^a-z0-9 ]", "")
                        .replaceAll("\\s+", " ")
                        .trim();
    }
}
