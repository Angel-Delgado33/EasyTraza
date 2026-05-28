/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO utilizado para el cambio de contraseña de un usuario autenticado.
 *
 * <p>
 * Contiene la contraseña actual y la nueva contraseña que el usuario desea
 * establecer.</p>
 *
 * <p>
 * Se utiliza en el endpoint de cambio de contraseña dentro del perfil de
 * usuario.</p>
 */
public class ChangePasswordDto {

    @NotBlank
    private String oldPassword;

    @NotBlank
    private String newPassword;

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
