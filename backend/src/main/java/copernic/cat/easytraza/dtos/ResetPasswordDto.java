/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO utilizado para restablecer la contraseña de un usuario.
 *
 * <p>
 * Se emplea en el proceso de recuperación de contraseña mediante token,
 * permitiendo establecer una nueva contraseña válida.</p>
 */
public class ResetPasswordDto {

    @NotBlank
    private String token;

    @NotBlank
    private String newPassword;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
