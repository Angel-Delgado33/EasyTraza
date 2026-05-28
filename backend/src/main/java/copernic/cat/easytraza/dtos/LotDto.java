/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import copernic.cat.easytraza.enums.EstatLot;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * DTO que representa un lote de materia prima.
 *
 * <p>Se utiliza para transferir información de lotes asociados a albaranes
 * de proveedor y procesos de producción.</p>
 *
 * <p>Incluye identificadores, estado, fechas de caducidad y datos de la materia prima.</p>
 */
public class LotDto {

    private Long loteId; // 👈 NUEVO

    private String loteCodigo; // 👈 antes loteId

    @NotNull
    private Long materiaPrimaId;

    @NotNull
    private EstatLot estat;

    @NotNull
    private LocalDate dataConsumPreferent;

    private String quantitat;

    private String materiaPrimaNombre;

    public Long getLoteId() {
        return loteId;
    }

    public void setLoteId(Long loteId) {
        this.loteId = loteId;
    }

    public String getLoteCodigo() {
        return loteCodigo;
    }

    public void setLoteCodigo(String loteCodigo) {
        this.loteCodigo = loteCodigo;
    }

    public Long getMateriaPrimaId() {
        return materiaPrimaId;
    }

    public void setMateriaPrimaId(Long materiaPrimaId) {
        this.materiaPrimaId = materiaPrimaId;
    }

    public EstatLot getEstat() {
        return estat;
    }

    public void setEstat(EstatLot estat) {
        this.estat = estat;
    }

    public LocalDate getDataConsumPreferent() {
        return dataConsumPreferent;
    }

    public void setDataConsumPreferent(LocalDate dataConsumPreferent) {
        this.dataConsumPreferent = dataConsumPreferent;
    }

    public String getQuantitat() {
        return quantitat;
    }

    public void setQuantitat(String quantitat) {
        this.quantitat = quantitat;
    }

    public String getMateriaPrimaNombre() {
        return materiaPrimaNombre;
    }

    public void setMateriaPrimaNombre(String materiaPrimaNombre) {
        this.materiaPrimaNombre = materiaPrimaNombre;
    }

}
