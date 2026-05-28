/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.security;

import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.repository.UsuariRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Filtro de seguridad JWT que se ejecuta una vez por cada petición HTTP.
 *
 * <p>
 * Su función es interceptar las solicitudes entrantes, extraer el token JWT del
 * header Authorization, validarlo y, si es correcto, establecer la
 * autenticación del usuario en el SecurityContext de Spring Security.</p>
 *
 * <p>
 * Este filtro permite que los endpoints protegidos puedan acceder al usuario
 * autenticado sin necesidad de volver a validar credenciales en cada
 * petición.</p>
 *
 * <p>
 * Flujo principal:
 * <ul>
 * <li>Extrae el token del header "Authorization: Bearer ..."</li>
 * <li>Obtiene el email desde el token mediante {@link JwtService}</li>
 * <li>Carga el usuario desde la base de datos</li>
 * <li>Valida el token</li>
 * <li>Construye un {@link UsernamePasswordAuthenticationToken}</li>
 * <li>Guarda la autenticación en {@link SecurityContextHolder}</li>
 * </ul>
 * </p>
 *
 * <p>
 * Si el token no es válido o no existe, la petición continúa sin
 * autenticación.</p>
 *
 * @author angel
 */
@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UsuariRepository repo;

    public JwtFilter(JwtService jwtService, UsuariRepository repo) {
        this.jwtService = jwtService;
        this.repo = repo;
    }

    /**
     * Filtra cada petición HTTP para comprobar si contiene un JWT válido.
     *
     * @param request petición HTTP entrante
     * @param response respuesta HTTP
     * @param filterChain cadena de filtros de Spring Security
     * @throws ServletException si ocurre un error en el filtrado
     * @throws IOException si ocurre un error de entrada/salida
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String path = request.getServletPath();

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            String token = authHeader.substring(7);
            String email = jwtService.extractEmail(token);

            if (email != null) {

                Usuari user = repo.findByEmail(email).orElse(null);

                if (user != null && jwtService.isTokenValid(token, user.getEmail())) {

                    UsernamePasswordAuthenticationToken auth
                            = new UsernamePasswordAuthenticationToken(
                                    user.getEmail(),
                                    null,
                                    List.of(new SimpleGrantedAuthority("ROLE_" + user.getRol().name()))
                            );

                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
        }

        filterChain.doFilter(request, response);
    }
}
