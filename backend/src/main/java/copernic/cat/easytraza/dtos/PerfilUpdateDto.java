/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO utilizado para la actualización del perfil de usuario.
 *
 * <p>
 * Permite modificar los datos básicos del usuario autenticado, como el nombre
 * completo y el correo electrónico.</p>
 */
public class PerfilUpdateDto {

    @NotBlank
    private String nombreCompleto;

    @Email
    @NotBlank
    private String email;

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
