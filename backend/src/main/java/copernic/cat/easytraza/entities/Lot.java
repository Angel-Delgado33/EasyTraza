/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import copernic.cat.easytraza.enums.EstatLot;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un lote de materia prima.
 *
 * <p>
 * Un lote es una unidad de stock asociada a una materia prima, proveniente de
 * un albarán de proveedor y utilizada en procesos de producción.</p>
 *
 * <p>
 * Incluye información de trazabilidad, estado, cantidad y relaciones con
 * albaranes y líneas de producción.</p>
 */
@Entity
public class Lot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loteId;  // el id real de la aplicación

    // Código o identificador del lote (proveniente del proveedor)
    @Column(nullable = false)
    private String loteCodigo;

    // Materia prima asociada
    @ManyToOne(optional = false)
    @JoinColumn(name = "materia_prima_id", nullable = false)
    private MateriaPrima materiaPrima;

    //Albaran asociado
    @ManyToOne
    @JoinColumn(name = "albara_id")
    private AlbaraProveidor albara;

    // Estado del lote
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstatLot estat;

    // Fecha de consumo preferente
    private LocalDate dataConsumPreferent;

    // Cantidad del lote
    @Column(nullable = false)
    private String quantitat;

    //relación con linea de producción
    @ManyToMany(mappedBy = "lots")
    @JsonIgnore
    private List<LiniaProduccio> linies = new ArrayList<>();

    public Lot() {
    }

    public AlbaraProveidor getAlbara() {
        return albara;
    }

    // Getters y setters
    public void setAlbara(AlbaraProveidor albara) {
        this.albara = albara;
    }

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

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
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

    public List<LiniaProduccio> getLinies() {
        return linies;
    }

    public void setLinies(List<LiniaProduccio> linies) {
        this.linies = linies;
    }

}
