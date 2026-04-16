/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.mapper;

import copernic.cat.easytraza.dtos.UsuariCardDto;
import copernic.cat.easytraza.entities.Usuari;

/**
 *
 * @author angel
 */
public class UsuariMapper {

    public static UsuariCardDto toCardDto(Usuari u) {
        return new UsuariCardDto(
                u.getId(),
                u.getNombreCompleto(),
                u.getRol()
        );
    }
}
