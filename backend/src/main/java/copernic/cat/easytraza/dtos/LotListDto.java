/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import java.time.LocalDate;

/**
 * DTO de listado de lotes.
 *
 * <p>Se utiliza para mostrar información resumida de los lotes en vistas
 * de consulta o listados.</p>
 *
 * <p>Incluye información del lote, materia prima asociada, albarán
 * y fechas relevantes de producción y entrada.</p>
 */
public class LotListDto {

    private Long loteId;

    private String loteCodigo;

    private String estat;

    private Long materiaPrimaId;
    private String materiaPrimaNombre;

    private Long albaraId;
    private String albaraNumero;

    private String quantitat;

    private LocalDate dataConsumPreferent;
    
    private LocalDate dataEntradaAlbara;

    // getters y setters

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

    public String getEstat() {
        return estat;
    }

    public void setEstat(String estat) {
        this.estat = estat;
    }

    public Long getMateriaPrimaId() {
        return materiaPrimaId;
    }

    public void setMateriaPrimaId(Long materiaPrimaId) {
        this.materiaPrimaId = materiaPrimaId;
    }

    public String getMateriaPrimaNombre() {
        return materiaPrimaNombre;
    }

    public void setMateriaPrimaNombre(String materiaPrimaNombre) {
        this.materiaPrimaNombre = materiaPrimaNombre;
    }

    public Long getAlbaraId() {
        return albaraId;
    }

    public void setAlbaraId(Long albaraId) {
        this.albaraId = albaraId;
    }

    public String getAlbaraNumero() {
        return albaraNumero;
    }

    public void setAlbaraNumero(String albaraNumero) {
        this.albaraNumero = albaraNumero;
    }

    public String getQuantitat() {
        return quantitat;
    }

    public void setQuantitat(String quantitat) {
        this.quantitat = quantitat;
    }

    public LocalDate getDataConsumPreferent() {
        return dataConsumPreferent;
    }

    public void setDataConsumPreferent(LocalDate dataConsumPreferent) {
        this.dataConsumPreferent = dataConsumPreferent;
    }

    public LocalDate getDataEntradaAlbara() {
        return dataEntradaAlbara;
    }

    public void setDataEntradaAlbara(LocalDate dataEntradaAlbara) {
        this.dataEntradaAlbara = dataEntradaAlbara;
    }
    
}
