/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.ChangePasswordDto;
import copernic.cat.easytraza.dtos.ForgotPasswordDto;
import copernic.cat.easytraza.dtos.PerfilUpdateDto;
import copernic.cat.easytraza.dtos.UsuariAdminDto;
import copernic.cat.easytraza.dtos.UsuariCreateDto;
import copernic.cat.easytraza.dtos.UsuariUpdateDto;
import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.service.UsuariService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;
import copernic.cat.easytraza.dtos.ResetPasswordDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controlador REST encargado de la gestión de usuarios del sistema.
 *
 * <p>
 * Permite realizar operaciones de administración y perfil de usuario,
 * incluyendo creación, consulta, actualización, eliminación y gestión de
 * credenciales.</p>
 *
 * <p>
 * También incluye endpoints de autenticación y recuperación de contraseña.</p>
 *
 * <p>
 * Expone endpoints bajo la ruta base: <code>/api/usuaris</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/usuaris")
@CrossOrigin(origins = "*")
public class UsuariController {

    private static final Logger logger
            = LoggerFactory.getLogger(UsuariController.class);
    @Autowired
    private UsuariService service;

    /**
     * Obtiene todos los usuarios con vista administrativa.
     *
     * @return lista de usuarios en formato administrativo
     */
    @GetMapping
    public List<UsuariAdminDto> getAll() {
        logger.info("Solicitud para obtener todos los usuarios (admin)");
        return service.getAll();
    }

    /**
     * Obtiene un usuario por su identificador.
     *
     * @param id identificador del usuario
     * @return usuario encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Usuari> getById(@PathVariable Long id) {
        logger.info("Solicitud para obtener usuario con id {}", id);
        return ResponseEntity.ok(service.getById(id));
    }

    /**
     * Crea un nuevo usuario.
     *
     * @param dto datos del usuario a crear
     * @return usuario creado
     */
    @PostMapping
    public ResponseEntity<Usuari> create(@Valid @RequestBody UsuariCreateDto dto) {
        logger.info("Solicitud para crear un nuevo usuario");
        Usuari u = new Usuari();
        u.setNombreCompleto(dto.getNombreCompleto());
        u.setEmail(dto.getEmail());
        u.setPassword(dto.getPassword());
        u.setRol(dto.getRol());
        logger.info("Usuario creado correctamente");
        return ResponseEntity.status(201).body(service.create(u));
    }

    /**
     * Actualiza un usuario existente.
     *
     * @param id identificador del usuario
     * @param dto datos a actualizar
     * @return usuario actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<Usuari> update(
            @PathVariable Long id,
            @RequestBody UsuariUpdateDto dto) {
        logger.info("Usuario actualizado correctamente con id {}", id);
        return ResponseEntity.ok(service.update(id, dto));
    }

    /**
     * Elimina un usuario del sistema.
     *
     * @param id identificador del usuario a eliminar
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        service.delete(id, email);
        logger.info("Usuario eliminado correctamente con id {}", id);
        return ResponseEntity.ok().build();
    }

    /**
     * Obtiene el perfil del usuario autenticado.
     *
     * @param auth información de autenticación
     * @return usuario autenticado
     */
    @GetMapping("/me")
    public ResponseEntity<Usuari> getMyProfile(Authentication auth) {
        logger.info("Solicitud de perfil propio para {}", auth.getName());

        return ResponseEntity.ok(
                service.getMyProfile(auth.getName())
        );
    }

    /**
     * Actualiza el perfil del usuario autenticado.
     *
     * @param auth información de autenticación
     * @param dto datos del perfil a actualizar
     * @return usuario actualizado
     */
    @PutMapping("/me")
    public ResponseEntity<Usuari> updateMyProfile(
            Authentication auth,
            @RequestBody PerfilUpdateDto dto) {
        logger.info("Actualización de perfil para {}", auth.getName());
        return ResponseEntity.ok(
                service.updateMyProfile(auth.getName(), dto)
        );
    }

    /**
     * Cambia la contraseña del usuario autenticado.
     *
     * @param auth información de autenticación
     * @param dto datos para cambio de contraseña
     * @return mensaje de confirmación
     */
    @PostMapping("/me/change-password")
    public ResponseEntity<?> changePassword(
            Authentication auth,
            @RequestBody ChangePasswordDto dto) {
        logger.info("Cambio de contraseña solicitado por {}", auth.getName());
        service.changePassword(auth.getName(), dto);
        logger.info("Contraseña cambiada correctamente para {}", auth.getName());
        return ResponseEntity.ok(
                Map.of("message", "Contraseña cambiada correctamente")
        );
    }

    /**
     * Inicia el proceso de recuperación de contraseña.
     *
     * @param dto email del usuario
     * @return respuesta vacía si el proceso se inicia correctamente
     */
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordDto dto) {
        logger.warn("Solicitud de recuperación de contraseña para {}", dto.getEmail());
        service.generateResetToken(dto.getEmail());
        logger.info("Token de recuperación generado para {}", dto.getEmail());
        return ResponseEntity.ok().build();
    }

    /**
     * Restablece la contraseña de un usuario.
     *
     * @param dto token y nueva contraseña
     * @return mensaje de confirmación
     */
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordDto dto) {
        logger.info("Intento de reset de contraseña con token");
        service.resetPassword(dto);
        logger.info("Contraseña restablecida correctamente");
        return ResponseEntity.ok(
                Map.of("message", "Contraseña actualizada")
        );
    }
}
