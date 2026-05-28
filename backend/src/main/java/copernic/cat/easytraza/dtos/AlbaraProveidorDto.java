/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO que representa un albarán de proveedor.
 *
 * <p>
 * Se utiliza para transferir la información de un albarán de proveedor entre el
 * backend y las capas externas (API REST / frontend).</p>
 *
 * <p>
 * Incluye datos del proveedor, fecha de entrada, número de albarán, lotes
 * asociados y usuario creador.</p>
 */
public class AlbaraProveidorDto {

    private Long id;

    @NotBlank
    private String numeroAlbara;

    @NotNull
    private LocalDate dataEntrada;

    @NotNull
    private Long proveidorId;

    private String proveidorNom;

    private List<LotDto> lots = new ArrayList<>();

    private Long creatPerId;
    private String creatPerNom;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroAlbara() {
        return numeroAlbara;
    }

    public void setNumeroAlbara(String numeroAlbara) {
        this.numeroAlbara = numeroAlbara;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public Long getProveidorId() {
        return proveidorId;
    }

    public void setProveidorId(Long proveidorId) {
        this.proveidorId = proveidorId;
    }

    public List<LotDto> getLots() {
        return lots;
    }

    public void setLots(List<LotDto> lots) {
        this.lots = lots;
    }

    public String getCreatPerNom() {
        return creatPerNom;
    }

    public void setCreatPerNom(String creatPerNom) {
        this.creatPerNom = creatPerNom;
    }

    public Long getCreatPerId() {
        return creatPerId;
    }

    public void setCreatPerId(Long creatPerId) {
        this.creatPerId = creatPerId;
    }

    public String getProveidorNom() {
        return proveidorNom;
    }

    public void setProveidorNom(String proveidorNom) {
        this.proveidorNom = proveidorNom;
    }

}
