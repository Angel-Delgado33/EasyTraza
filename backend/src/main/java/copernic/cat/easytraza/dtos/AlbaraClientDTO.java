/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import copernic.cat.easytraza.enums.EstatAlbaraClient;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO que representa un albarán de cliente.
 *
 * <p>
 * Se utiliza para transferir la información de un albarán entre el backend y
 * las capas superiores (API REST / frontend).</p>
 *
 * <p>
 * Incluye información del cliente, fecha, estado y las líneas de producción
 * asociadas.</p>
 */
public class AlbaraClientDTO {

    private Long id;
    private Long clientId;
    private LocalDateTime dataHora;
    private List<LiniaProduccioDTO> linies;
    private EstatAlbaraClient estat;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public List<LiniaProduccioDTO> getLinies() {
        return linies;
    }

    public void setLinies(List<LiniaProduccioDTO> linies) {
        this.linies = linies;
    }

    public EstatAlbaraClient getEstat() {
        return estat;
    }

    public void setEstat(EstatAlbaraClient estat) {
        this.estat = estat;
    }

}
