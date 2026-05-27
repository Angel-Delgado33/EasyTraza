/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import copernic.cat.easytraza.dtos.ChangePasswordDto;
import copernic.cat.easytraza.dtos.ForgotPasswordDto;
import copernic.cat.easytraza.dtos.PerfilUpdateDto;
import copernic.cat.easytraza.dtos.UsuariAdminDto;
import copernic.cat.easytraza.dtos.UsuariCardDto;
import copernic.cat.easytraza.dtos.UsuariCreateDto;
import copernic.cat.easytraza.dtos.UsuariUpdateDto;
import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.repository.UsuariRepository;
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

/**
 * Controlador REST encargado de la gestión de usuarios del sistema.
 *
 * <p>Permite realizar operaciones de administración y perfil de usuario,
 * incluyendo creación, consulta, actualización, eliminación y gestión
 * de credenciales.</p>
 *
 * <p>También incluye endpoints de autenticación y recuperación de contraseña.</p>
 *
 * <p>Expone endpoints bajo la ruta base: <code>/api/usuaris</code></p>
 *
 * @author angel
 */
@RestController
@RequestMapping("/api/usuaris")
@CrossOrigin(origins = "*")
public class UsuariController {

    @Autowired
    private UsuariService service;
    /**
     * Obtiene todos los usuarios con vista administrativa.
     *
     * @return lista de usuarios en formato administrativo
     */
    @GetMapping
    public List<UsuariAdminDto> getAll() {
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

        Usuari u = new Usuari();
        u.setNombreCompleto(dto.getNombreCompleto());
        u.setEmail(dto.getEmail());
        u.setPassword(dto.getPassword());
        u.setRol(dto.getRol());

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

        service.changePassword(auth.getName(), dto);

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
        service.generateResetToken(dto.getEmail());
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

        service.resetPassword(dto);

        return ResponseEntity.ok(
                Map.of("message", "Contraseña actualizada")
        );
    }
}
