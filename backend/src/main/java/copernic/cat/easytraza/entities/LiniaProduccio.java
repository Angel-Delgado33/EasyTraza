/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa una línea de producción.
 *
 * <p>
 * Una línea de producción define una cantidad de producto final fabricado por
 * un usuario, asociada opcionalmente a un albarán de cliente y a varios
 * lotes.</p>
 *
 * <p>
 * Gestiona la relación entre producto final, usuario, albarán y lotes
 * utilizados.</p>
 */
@Entity
public class LiniaProduccio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private ProductoFinal productoFinal;

    @Column(nullable = false)
    private int quantitat;

    @ManyToOne(optional = false)
    private Usuari usuari;

    @ManyToOne
    @JsonBackReference
    private AlbaraClient albaraClient;

    @ManyToMany
    @JoinTable(
            name = "linia_lot",
            joinColumns = @JoinColumn(name = "linia_id"),
            inverseJoinColumns = @JoinColumn(name = "lot_id")
    )
    @JsonIgnore
    private List<Lot> lots = new ArrayList<>();

    public LiniaProduccio() {
    }
    // =========================
    // AUX JSON
    // =========================

    @JsonProperty("albaraClientId")
    public Long getAlbaraClientId() {

        if (albaraClient == null) {
            return null;
        }

        return albaraClient.getId();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductoFinal getProductoFinal() {
        return productoFinal;
    }

    public void setProductoFinal(ProductoFinal productoFinal) {
        this.productoFinal = productoFinal;
    }

    public int getQuantitat() {
        return quantitat;
    }

    public void setQuantitat(int quantitat) {
        this.quantitat = quantitat;
    }

    public Usuari getUsuari() {
        return usuari;
    }

    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

    public AlbaraClient getAlbaraClient() {
        return albaraClient;
    }

    public void setAlbaraClient(AlbaraClient albaraClient) {
        this.albaraClient = albaraClient;
    }

    public List<Lot> getLots() {
        return lots;
    }

    public void setLots(List<Lot> lots) {
        this.lots = lots;
    }

}
