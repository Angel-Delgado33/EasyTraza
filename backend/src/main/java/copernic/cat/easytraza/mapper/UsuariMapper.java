/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.mapper;

import copernic.cat.easytraza.dtos.UsuariCardDto;
import copernic.cat.easytraza.entities.Usuari;

/**
 * Mapper utilitario para la entidad {@link Usuari}.
 *
 * <p>
 * Se encarga de convertir entidades {@link Usuari} en DTOs utilizados en la
 * capa de presentación.</p>
 */
public class UsuariMapper {

    /**
     * Convierte un usuario en su representación de tarjeta (card DTO).
     *
     * @param u entidad usuario
     * @return DTO simplificado con datos básicos del usuario
     */
    public static UsuariCardDto toCardDto(Usuari u) {
        return new UsuariCardDto(
                u.getId(),
                u.getNombreCompleto(),
                u.getRol()
        );
    }
}
