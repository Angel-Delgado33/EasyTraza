/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import copernic.cat.easytraza.enums.EstatAlbaraClient;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un albarán de cliente.
 *
 * <p>
 * Un albarán de cliente agrupa las líneas de producción asociadas a una entrega
 * realizada a un cliente, junto con su estado y fechas relevantes.</p>
 *
 * <p>
 * Gestiona la relación con el cliente y las líneas de producción asociadas.</p>
 */
@Entity
public class AlbaraClient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    private EstatAlbaraClient estat;

    @ManyToOne(optional = false)
    private Client client;

    private LocalDateTime dataEntrega;

    @OneToMany(mappedBy = "albaraClient", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<LiniaProduccio> linies = new ArrayList<>();

    public void addLinia(LiniaProduccio linia) {
        linies.add(linia);
        linia.setAlbaraClient(this);
    }

    public void removeLinia(LiniaProduccio linia) {
        linies.remove(linia);
        linia.setAlbaraClient(null);
    }

    //Getters Setters
    public AlbaraClient() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public EstatAlbaraClient getEstat() {
        return estat;
    }

    public void setEstat(EstatAlbaraClient estat) {
        this.estat = estat;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<LiniaProduccio> getLinies() {
        return linies;
    }

    public void setLinies(List<LiniaProduccio> linies) {
        this.linies.clear();
        for (LiniaProduccio l : linies) {
            addLinia(l);
        }
    }

    public LocalDateTime getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDateTime dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

}
