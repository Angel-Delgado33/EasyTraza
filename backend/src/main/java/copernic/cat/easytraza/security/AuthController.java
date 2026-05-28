/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.security;

import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.repository.UsuariRepository;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de autenticación del sistema.
 *
 * <p>
 * Gestiona el inicio de sesión de usuarios y la generación de tokens JWT para
 * acceso a la API protegida.</p>
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private static final Logger logger
            = LoggerFactory.getLogger(AuthController.class);

    private final UsuariRepository repo;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    public AuthController(UsuariRepository repo,
            JwtService jwtService,
            AuthenticationManager authManager) {
        this.repo = repo;
        this.jwtService = jwtService;
        this.authManager = authManager;
    }

    /**
     * Realiza el login de un usuario mediante email y contraseña.
     *
     * <p>
     * Autentica las credenciales y genera un token JWT si son válidas.</p>
     *
     * @param body mapa con "email" y "password"
     * @return token JWT y datos básicos del usuario
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        logger.info("Intento de login para {}", email);
        String password = body.get("password");

        try {
            // 🔐 AUTENTICACIÓN REAL CON SPRING
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );
        } catch (Exception e) {
            logger.warn("Login fallido para {}", email);
            return ResponseEntity.status(401)
                    .body(Map.of("error", "Credenciales incorrectas"));
        }

        // 👤 Cargar usuario desde BD
        Usuari user = repo.findByEmail(email)
                .orElseThrow();
        logger.info("Login correcto para {}", email);

        // 🔑 Generar JWT
        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRol().name()
        );

        return ResponseEntity.ok(Map.of(
                "token", token,
                "user", Map.of(
                        "id", user.getId(),
                        "nombreCompleto", user.getNombreCompleto(),
                        "email", user.getEmail(),
                        "rol", user.getRol()
                )
        ));
    }

    /**
     * Devuelve una lista simplificada de usuarios para pantalla de login.
     *
     * @return lista de usuarios con datos básicos
     */
    @GetMapping("/users")
    public List getLoginUsers() {
        logger.info("Solicitud de lista de usuarios para login");
        return repo.findAll().stream().map(u -> Map.of(
                "id", u.getId(),
                "nombreCompleto", u.getNombreCompleto(),
                "email", u.getEmail()
        )).toList();
    }

    /**
     * Login simplificado para dispositivos móviles sin contraseña.
     *
     * @param body mapa con el email del usuario
     * @return token JWT y datos básicos del usuario
     */
    @PostMapping("/mobile-login")
    public ResponseEntity<?> mobileLogin(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        logger.info("Mobile login solicitado para {}", email);

        Usuari user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRol().name()
        );
        logger.info("Mobile login correcto para {}", email);
        return ResponseEntity.ok(Map.of(
                "token", token,
                "user", Map.of(
                        "id", user.getId(),
                        "nombreCompleto", user.getNombreCompleto(),
                        "email", user.getEmail(),
                        "rol", user.getRol()
                )
        ));
    }
}
