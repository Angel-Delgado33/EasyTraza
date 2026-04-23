/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.AlbaraProveidorDto;
import copernic.cat.easytraza.dtos.LotDto;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;

/**
 *
 * @author angel
 */
@Service
public class AlbaranParserService {
    
    private String normalizar(String s) {
    return s == null ? null :
            s.toLowerCase()
            .replaceAll("[^a-z0-9 ]", "")
            .replaceAll("\\s+", " ")
            .trim();
}

    public AlbaraProveidorDto parse(String text) {

        AlbaraProveidorDto dto = new AlbaraProveidorDto();

        if (text == null || text.isBlank()) {
            return dto;
        }

        String cleanText = text.replace("\r", "\n");

        // =========================
        // 🧾 1. NÚMERO ALBARÁN (FIABLE)
        // =========================
        Matcher mNum = Pattern.compile(
                "(?:ALBAR[AÁ]N|ALB)\\s*[:\\-]?\\s*([A-Z0-9\\-]{4,})",
                Pattern.CASE_INSENSITIVE
        ).matcher(cleanText);

        if (mNum.find()) {
            dto.setNumeroAlbara(mNum.group(1).trim());
        }

        // =========================
        // 📅 2. FECHA (SOLO SI INDICADA)
        // =========================
        Matcher mDate = Pattern.compile(
                "(?:FECHA)\\s*[:\\-]?\\s*(\\d{2})[\\/\\-](\\d{2})[\\/\\-](\\d{4})",
                Pattern.CASE_INSENSITIVE
        ).matcher(cleanText);

        if (mDate.find()) {
            dto.setDataEntrada(LocalDate.of(
                    Integer.parseInt(mDate.group(3)),
                    Integer.parseInt(mDate.group(2)),
                    Integer.parseInt(mDate.group(1))
            ));
        }

        // =========================
        // 🏢 3. PROVEEDOR
        // =========================
        Matcher mProv = Pattern.compile(
                "(?:PROVEEDOR|PROV)\\s*[:\\-]?\\s*(.+)",
                Pattern.CASE_INSENSITIVE
        ).matcher(cleanText);

        if (mProv.find()) {

            String nombre = mProv.group(1)
                    .replaceAll("[^a-zA-Z0-9 .-]", "")
                    .trim();

            dto.setProveidorNom(nombre);
        }

        // =========================
// 📦 LOTES FLEXIBLES (REAL)
// =========================
        List<LotDto> lots = new ArrayList<>();
        String[] lines = cleanText.split("\n");

        for (String line : lines) {

            String original = line.trim();
            if (original.isBlank()) {
                continue;
            }

            String lower = original.toLowerCase();

            // 👉 SOLO PROCESAR LÍNEAS QUE TENGAN LOTE
            if (!lower.contains("lote")) {
                continue;
            }

            LotDto lot = new LotDto();

            // =========================
            // 🔢 1. LOTE
            // =========================
            Matcher loteMatcher = Pattern.compile(
                    "lote[-\\s]*([a-zA-Z0-9\\-]+)",
                    Pattern.CASE_INSENSITIVE
            ).matcher(original);

            if (loteMatcher.find()) {
                lot.setLoteCodigo(loteMatcher.group(1));
            }

            // =========================
            // 📊 2. CANTIDAD
            // =========================
            Matcher qtyMatcher = Pattern.compile(
                    "(\\d+(?:[\\.,]\\d+)?)\\s*(kg|g|l|ml)",
                    Pattern.CASE_INSENSITIVE
            ).matcher(original);

            if (qtyMatcher.find()) {
                lot.setQuantitat(qtyMatcher.group(1));
            }

            // =========================
            // 📅 3. FECHA CONSUMO
            // =========================
            Matcher dateMatcher = Pattern.compile(
                    "(\\d{2})/(\\d{2})/(\\d{4})"
            ).matcher(original);

            LocalDate fecha = null;
            while (dateMatcher.find()) {
                fecha = LocalDate.of(
                        Integer.parseInt(dateMatcher.group(3)),
                        Integer.parseInt(dateMatcher.group(2)),
                        Integer.parseInt(dateMatcher.group(1))
                );
            }

            if (fecha != null) {
                lot.setDataConsumPreferent(fecha);
            }

            // =========================
            // 🥩 4. PRODUCTO (LO QUE SOBRA)
            // =========================
            String producto = original
                    .replaceAll("(?i)lote[-\\s]*[a-zA-Z0-9\\-]+", "")
                    .replaceAll("(\\d+(?:[\\.,]\\d+)?)\\s*(kg|g|l|ml)", "")
                    .replaceAll("\\d{2}/\\d{2}/\\d{4}", "")
                    .replaceAll("[^a-zA-Z ]", "")
                    .trim();

            if (!producto.isBlank()) {
                lot.setMateriaPrimaNombre(producto);
            }

            // =========================
            // DEFAULT
            // =========================
            lot.setEstat(copernic.cat.easytraza.enums.EstatLot.DISPONIBLE);

            // 👉 VALIDAR
            if (lot.getLoteCodigo() != null) {
                lots.add(lot);
            }
        }

        dto.setLots(lots);

        return dto;
    }
}
