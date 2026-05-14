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

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

/**
 *
 * @author angel
 */
@Service
public class UsuariService {

    @Autowired
    private UsuariRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PasswordResetTokenRepository tokenRepo;

    @Autowired
    private JavaMailSender mailSender;


    /* ===== GET ALL ===== */
    public List<UsuariAdminDto> getAll() {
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

    /* ===== GET BY ID ===== */
    public Usuari getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    /* ===== CREATE ===== */
    public Usuari create(Usuari u) {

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

        return repo.save(u);
    }

    /* ===== UPDATE ===== */
    public Usuari update(Long id, UsuariUpdateDto dto) {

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

        return repo.save(existing);
    }

    /* ===== DELETE ===== */
    public void delete(Long id, String currentEmail) {

        Usuari userToDelete = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        // 🚫 NO permitir borrarte a ti mismo
        if (userToDelete.getEmail().equals(currentEmail)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No puedes eliminar tu propio usuario");
        }

        if (id == 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se puede eliminar el admin principal");
        }

        repo.deleteById(id);
    }

    public Usuari getMyProfile(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Usuari updateMyProfile(String currentEmail, PerfilUpdateDto dto) {

        Usuari user = repo.findByEmail(currentEmail)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!user.getEmail().equals(dto.getEmail())
                && repo.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("El email ya está en uso");
        }

        user.setNombreCompleto(dto.getNombreCompleto());
        user.setEmail(dto.getEmail());

        return repo.save(user);
    }

    public void changePassword(String email, ChangePasswordDto dto) {

        Usuari user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("La contraseña actual no es correcta");
        }

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));

        repo.save(user);
    }

    @Transactional
    public void generateResetToken(String email) {

        Usuari user = repo.findByEmail(email).orElse(null);
        if (user == null) {
            return;
        }

        // 🔥 BORRAR token existente de forma segura
        tokenRepo.findByUserId(user.getId())
                .ifPresent(tokenRepo::delete);

        tokenRepo.flush(); // 🔥 fuerza sincronización con DB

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
    }

    public void resetPassword(ResetPasswordDto dto) {

        PasswordResetToken token = tokenRepo.findByToken(dto.getToken())
                .orElseThrow(() -> new RuntimeException("Token inválido"));

        if (token.getExpiryDate().isBefore(java.time.LocalDateTime.now())) {
            throw new RuntimeException("Token expirado");
        }

        Usuari user = token.getUser();

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));

        repo.save(user);

        tokenRepo.delete(token);
    }
}
