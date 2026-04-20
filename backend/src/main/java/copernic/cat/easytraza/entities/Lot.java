/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.entities;

import copernic.cat.easytraza.enums.EstatLot;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

/**
 *
 * @author angel
 */


@Entity
public class Lot {

    // Código o identificador del lote (proveniente del proveedor)
    @Id
    @Column(nullable = false, unique = true)
    private String loteId;

    // Materia prima asociada
    @ManyToOne(optional = false)
    @JoinColumn(name = "materia_prima_id", nullable = false)
    private MateriaPrima materiaPrima;

    // Estado del lote
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstatLot estat;

    // Fecha de consumo preferente
    private LocalDate dataConsumPreferent;

    // Cantidad del lote
    @Column(nullable = false)
    private String quantitat;

    public Lot() {}

    // Getters y setters

    public String getLoteId() { return loteId; }
    public void setLoteId(String loteId) { this.loteId = loteId; }

    public MateriaPrima getMateriaPrima() { return materiaPrima; }
    public void setMateriaPrima(MateriaPrima materiaPrima) { this.materiaPrima = materiaPrima; }

    public EstatLot getEstat() { return estat; }
    public void setEstat(EstatLot estat) { this.estat = estat; }

    public LocalDate getDataConsumPreferent() { return dataConsumPreferent; }
    public void setDataConsumPreferent(LocalDate dataConsumPreferent) {
        this.dataConsumPreferent = dataConsumPreferent;
    }

    public String getQuantitat() {
        return quantitat;
    }

    public void setQuantitat(String quantitat) {
        this.quantitat = quantitat;
    }
    
}
