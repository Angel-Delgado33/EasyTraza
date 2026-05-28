/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.security;

import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.repository.UsuariRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de obtener el usuario autenticado actualmente.
 *
 * <p>
 * Se basa en el contexto de seguridad de Spring Security para recuperar el
 * email del usuario autenticado y cargar su entidad desde la base de datos.</p>
 */
@Service
public class CurrentUserService {
      private static final Logger logger =
            LoggerFactory.getLogger(CurrentUserService.class);

    private final UsuariRepository repo;

    public CurrentUserService(UsuariRepository repo) {
        this.repo = repo;
    }

    /**
     * Obtiene el usuario actualmente autenticado en el sistema.
     *
     * @return entidad {@link Usuari} del usuario logueado
     * @throws RuntimeException si el usuario no existe en la base de datos
     */
    public Usuari getCurrentUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
 logger.info("Obteniendo usuario actual autenticado: {}", email);
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}
