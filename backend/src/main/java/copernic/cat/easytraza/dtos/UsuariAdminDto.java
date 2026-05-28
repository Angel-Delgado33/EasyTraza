/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import copernic.cat.easytraza.enums.UsuariRol;

/**
 * DTO utilizado para la vista administrativa de usuarios.
 *
 * <p>
 * Proporciona una representación simplificada del usuario, incluyendo solo los
 * datos necesarios para gestión administrativa.</p>
 */
public class UsuariAdminDto {

    private Long id;
    private String nombreCompleto;
    private String email;
    private UsuariRol rol;

    public UsuariAdminDto(Long id, String nombreCompleto, String email, UsuariRol rol) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.rol = rol;
    }

    public Long getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public UsuariRol getRol() {
        return rol;
    }
}
