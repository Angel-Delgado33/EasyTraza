/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.security;

import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.repository.UsuariRepository;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author angel
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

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

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        try {
            // 🔐 AUTENTICACIÓN REAL CON SPRING
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );
        } catch (Exception e) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", "Credenciales incorrectas"));
        }

        // 👤 Cargar usuario desde BD
        Usuari user = repo.findByEmail(email)
                .orElseThrow();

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

    //vista tipo netflix en el login
    @GetMapping("/users")
    public List getLoginUsers() {
        return repo.findAll().stream().map(u -> Map.of(
                "id", u.getId(),
                "nombreCompleto", u.getNombreCompleto(),
                "email", u.getEmail()
        )).toList();
    }

    @PostMapping("/mobile-login")
    public ResponseEntity<?> mobileLogin(@RequestBody Map<String, String> body) {

        String email = body.get("email");

        Usuari user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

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
}
