/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

/**
 * DTO utilizado para iniciar el proceso de recuperación de contraseña.
 *
 * <p>
 * Contiene el email del usuario al que se le enviará el enlace o token de
 * recuperación de contraseña.</p>
 */
public class ForgotPasswordDto {

    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
