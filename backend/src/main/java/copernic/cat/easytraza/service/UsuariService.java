/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import copernic.cat.easytraza.dtos.ChangePasswordDto;
import copernic.cat.easytraza.dtos.PerfilUpdateDto;
import copernic.cat.easytraza.dtos.ResetPasswordDto;
import copernic.cat.easytraza.dtos.UsuariAdminDto;
import copernic.cat.easytraza.dtos.UsuariUpdateDto;

import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.entities.PasswordResetToken;

import copernic.cat.easytraza.repository.UsuariRepository;
import copernic.cat.easytraza.repository.PasswordResetTokenRepository;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

/**
 * Servicio encargado de la gestión de usuarios del sistema.
 *
 * <p>
 * Incluye operaciones CRUD, gestión de perfil de usuario, cambio de contraseña
 * y sistema de recuperación de contraseña mediante tokens enviados por
 * email.</p>
 *
 * <p>
 * Este servicio integra seguridad con Spring Security y envío de correos
 * mediante {@link org.springframework.mail.javamail.JavaMailSender}.</p>
 *
 * <p>
 * Funcionalidades principales:
 * <ul>
 * <li>Gestión de usuarios (crear, actualizar, eliminar)</li>
 * <li>Gestión de perfil personal</li>
 * <li>Cambio de contraseña autenticado</li>
 * <li>Recuperación de contraseña mediante token</li>
 * </ul>
 * </p>
 *
 * @author angel
 */
@Service
public class UsuariService {

    private static final Logger log
            = LoggerFactory.getLogger(UsuariService.class);

    @Autowired
    private UsuariRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PasswordResetTokenRepository tokenRepo;

    @Autowired
    private JavaMailSender mailSender;

    /**
     * Obtiene todos los usuarios del sistema en formato DTO de administración.
     *
     * @return lista de {@link UsuariAdminDto}
     */
    public List<UsuariAdminDto> getAll() {
        log.info("Obteniendo todos los usuarios (admin DTO)");
        return repo.findAll()
                .stream()
                .map(u -> new UsuariAdminDto(
                u.getId(),
                u.getNombreCompleto(),
                u.getEmail(),
                u.getRol()
        ))
                .toList();
    }

    /**
     * Obtiene un usuario por su identificador.
     *
     * @param id identificador del usuario
     * @return entidad {@link Usuari}
     * @throws ResponseStatusException si el usuario no existe
     */
    public Usuari getById(Long id) {
        log.info("Buscando usuario por ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    /**
     * Crea un nuevo usuario en el sistema.
     *
     * <p>
     * Validaciones:
     * <ul>
     * <li>La contraseña es obligatoria</li>
     * <li>El rol es obligatorio</li>
     * <li>El email no puede repetirse</li>
     * </ul>
     * </p>
     *
     * @param u usuario a crear
     * @return usuario guardado
     * @throws ResponseStatusException si los datos no son válidos
     */
    public Usuari create(Usuari u) {
        log.info("Creando usuario: {}", u.getEmail());
        if (u.getPassword() == null || u.getPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }

        if (u.getRol() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El rol es obligatorio");
        }

        if (repo.findByEmail(u.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El email ya está en uso");
        }

        u.setPassword(passwordEncoder.encode(u.getPassword()));
        log.info("Usuario creado con ID: {}", u.getId());
        return repo.save(u);
    }

    /**
     * Actualiza un usuario existente.
     *
     * <p>
     * Permite cambiar datos personales y contraseña opcionalmente.</p>
     *
     * @param id identificador del usuario
     * @param dto datos de actualización
     * @return usuario actualizado
     */
    public Usuari update(Long id, UsuariUpdateDto dto) {
        log.info("Actualizando usuario ID: {}", id);

        Usuari existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!existing.getEmail().equals(dto.getEmail())
                && repo.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("El email ya está en uso");
        }

        existing.setNombreCompleto(dto.getNombreCompleto());
        existing.setEmail(dto.getEmail());
        existing.setRol(dto.getRol());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        log.info("Usuario actualizado ID: {}", id);
        return repo.save(existing);
    }

    /**
     * Elimina un usuario del sistema con restricciones de seguridad.
     *
     * <p>
     * No permite:
     * <ul>
     * <li>Eliminarse a sí mismo</li>
     * <li>Eliminar el usuario administrador principal</li>
     * </ul>
     * </p>
     *
     * @param id identificador del usuario a eliminar
     * @param currentEmail email del usuario autenticado
     */
    public void delete(Long id, String currentEmail) {
        log.info("Eliminando usuario ID: {}", id);
        Usuari userToDelete = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        // 🚫 NO permitir borrarte a ti mismo
        if (userToDelete.getEmail().equals(currentEmail)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No puedes eliminar tu propio usuario");
        }

        if (id == 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se puede eliminar el admin principal");
        }
        log.info("Usuario eliminado ID: {}", id);
        repo.deleteById(id);
    }

    /**
     * Obtiene el perfil del usuario autenticado.
     *
     * @param email email del usuario autenticado
     * @return entidad {@link Usuari}
     */
    public Usuari getMyProfile(String email) {
        log.info("Obteniendo perfil: {}", email);
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    /**
     * Actualiza el perfil del usuario autenticado.
     *
     * @param currentEmail email del usuario autenticado
     * @param dto datos del perfil
     * @return usuario actualizado
     */
    public Usuari updateMyProfile(String currentEmail, PerfilUpdateDto dto) {
        log.info("Actualizando perfil: {}", currentEmail);
        Usuari user = repo.findByEmail(currentEmail)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!user.getEmail().equals(dto.getEmail())
                && repo.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("El email ya está en uso");
        }

        user.setNombreCompleto(dto.getNombreCompleto());
        user.setEmail(dto.getEmail());
        log.info("Perfil actualizado: {}", currentEmail);
        return repo.save(user);
    }

    /**
     * Cambia la contraseña del usuario autenticado.
     *
     * @param email email del usuario
     * @param dto datos de cambio de contraseña
     * @throws RuntimeException si la contraseña actual no es correcta
     */
    public void changePassword(String email, ChangePasswordDto dto) {
        log.info("Cambio de contraseña: {}", email);
        Usuari user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("La contraseña actual no es correcta");
        }

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        log.info("Password cambiada: {}", email);
        repo.save(user);
    }

    /**
     * Genera un token de recuperación de contraseña y lo envía por email.
     *
     * <p>
     * Si el usuario existe:
     * <ul>
     * <li>Elimina tokens anteriores</li>
     * <li>Genera un nuevo token con expiración de 1 hora</li>
     * <li>Envía un correo con el enlace de recuperación</li>
     * </ul>
     * </p>
     *
     * @param email email del usuario
     */
    @Transactional
    public void generateResetToken(String email) {
        log.info("Generando reset token: {}", email);
        Usuari user = repo.findByEmail(email).orElse(null);
        if (user == null) {
            log.warn("⚠️ Reset token solicitado para email inexistente: {}", email);
            return;
        }

        //BORRAR token existente de forma segura
        tokenRepo.findByUserId(user.getId())
                .ifPresent(tokenRepo::delete);

        tokenRepo.flush(); //fuerza sincronización con DB

        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setToken(token);
        resetToken.setUser(user);
        resetToken.setExpiryDate(LocalDateTime.now().plusHours(1));

        tokenRepo.save(resetToken);

        String link = "http://localhost:8080/resetpassword.html?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Recuperación de contraseña");
        message.setText(
                "Hola,\n\n"
                + "Hemos recibido una solicitud para restablecer tu contraseña.\n\n"
                + "Pulsa el siguiente enlace para continuar:\n\n"
                + link + "\n\n"
                + "⚠️ Este enlace caduca en 1 hora.\n"
                + "Si no has solicitado este cambio, puedes ignorar este mensaje.\n\n"
                + "EasyTraza"
        );

        mailSender.send(message);
        log.info("Email de reset enviado a: {}", email);
    }

    /**
     * Restablece la contraseña usando un token válido.
     *
     * <p>
     * Valida que el token exista y no haya expirado.</p>
     *
     * @param dto datos del restablecimiento (token + nueva contraseña)
     * @throws RuntimeException si el token es inválido o expirado
     */
    public void resetPassword(ResetPasswordDto dto) {
        log.info(" Reset password con token");
        PasswordResetToken token = tokenRepo.findByToken(dto.getToken())
                .orElseThrow(() -> new RuntimeException("Token inválido"));

        if (token.getExpiryDate().isBefore(java.time.LocalDateTime.now())) {
            throw new RuntimeException("Token expirado");
        }

        Usuari user = token.getUser();

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));

        repo.save(user);

        tokenRepo.delete(token);
        log.info("Password reseteada correctamente para user ID: {}", user.getId());
    }
}
