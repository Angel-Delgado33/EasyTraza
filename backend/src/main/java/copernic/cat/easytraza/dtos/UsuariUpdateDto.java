/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import copernic.cat.easytraza.enums.UsuariRol;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO utilizado para la actualización de usuarios.
 *
 * <p>Permite modificar los datos principales de un usuario existente,
 * incluyendo nombre, email, contraseña (opcional) y rol.</p>
 */
public class UsuariUpdateDto {

    @NotBlank
    private String nombreCompleto;

    @NotBlank
    @Email
    private String email;

    private String password; // opcional

    private UsuariRol rol;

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UsuariRol getRol() {
        return rol;
    }

    public void setRol(UsuariRol rol) {
        this.rol = rol;
    }
    
    
}
