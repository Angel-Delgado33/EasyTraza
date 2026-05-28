/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import copernic.cat.easytraza.enums.UsuariRol;

/**
 * DTO utilizado para representar un usuario en formato tarjeta (vista
 * resumida).
 *
 * <p>
 * Se usa principalmente en listados donde solo se necesitan datos básicos del
 * usuario como identificación, nombre y rol.</p>
 */
public class UsuariCardDto {

    private Long id;
    private String nombreCompleto;
    private UsuariRol rol;

    public UsuariCardDto() {
    }

    public UsuariCardDto(Long id, String nombreCompleto, UsuariRol rol) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public UsuariRol getRol() {
        return rol;
    }

    public void setRol(UsuariRol rol) {
        this.rol = rol;
    }
}
