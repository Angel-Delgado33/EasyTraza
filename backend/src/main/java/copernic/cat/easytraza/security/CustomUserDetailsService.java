/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.security;

import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.repository.UsuariRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

/**
 * Servicio de integración con Spring Security encargado de cargar los detalles
 * del usuario desde la base de datos para el proceso de autenticación.
 *
 * <p>
 * Implementa
 * {@link org.springframework.security.core.userdetails.UserDetailsService} y es
 * utilizado automáticamente por Spring Security durante el login para validar
 * credenciales y construir el objeto de autenticación.</p>
 *
 * <p>
 * Convierte la entidad {@link copernic.cat.easytraza.entities.Usuari} en un
 * objeto {@link org.springframework.security.core.userdetails.UserDetails}
 * compatible con Spring Security.</p>
 *
 * @author angel
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger
            = LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final UsuariRepository repo;

    /**
     * Constructor con inyección del repositorio de usuarios.
     *
     * @param repo repositorio de acceso a datos de
     * {@link copernic.cat.easytraza.entities.Usuari}
     */
    public CustomUserDetailsService(UsuariRepository repo) {
        this.repo = repo;
    }

    /**
     * Carga un usuario por su email (usado como username en el sistema).
     *
     * @param email correo electrónico del usuario
     * @return detalles del usuario en formato Spring Security
     * {@link UserDetails}
     * @throws UsernameNotFoundException si el usuario no existe en la base de
     * datos
     */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        logger.info("Intento de carga de usuario para autenticación: {}", email);

        Usuari u = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        logger.info("Usuario cargado correctamente para autenticación: {}", email);
        return User.builder()
                .username(u.getEmail())
                .password(u.getPassword())
                .roles(u.getRol().name())
                .build();
    }
}
