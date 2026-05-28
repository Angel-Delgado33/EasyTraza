/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración principal de seguridad de Spring Security.
 *
 * <p>
 * Esta clase define la configuración completa del sistema de autenticación y
 * autorización, incluyendo JWT, CORS, filtros de seguridad y políticas de
 * sesión.</p>
 *
 * <p>
 * Características principales:
 * <ul>
 * <li>Autenticación basada en JWT (stateless)</li>
 * <li>Protección de endpoints REST bajo /api/**</li>
 * <li>Excepción de endpoints públicos como /auth/** y recuperación de
 * contraseña</li>
 * <li>Configuración de CORS global</li>
 * <li>Uso de BCrypt para encriptación de contraseñas</li>
 * </ul>
 * </p>
 *
 * @author angel
 */
@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final JwtFilter jwtFilter;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param userDetailsService servicio que carga usuarios desde la base de
     * datos
     * @param jwtFilter filtro encargado de validar JWT en cada petición
     */
    public SecurityConfig(CustomUserDetailsService userDetailsService,
            JwtFilter jwtFilter) {
        this.userDetailsService = userDetailsService;
        this.jwtFilter = jwtFilter;
    }

    /**
     * Bean que define el codificador de contraseñas.
     *
     * @return instancia de BCryptPasswordEncoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Proveedor de autenticación basado en base de datos.
     *
     * @return DaoAuthenticationProvider configurado con UserDetailsService y
     * PasswordEncoder
     */
    @Bean
    public DaoAuthenticationProvider authProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    /**
     * Manager de autenticación principal de Spring Security.
     *
     * @param config configuración de autenticación de Spring
     * @return AuthenticationManager
     * @throws Exception si falla la creación del manager
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    /**
     * Configura la cadena de filtros de seguridad HTTP.
     *
     * <p>
     * Define políticas de acceso, desactiva CSRF, habilita JWT y configura
     * rutas públicas/protegidas.</p>
     *
     * @param http configuración HTTP de seguridad
     * @return SecurityFilterChain configurado
     * @throws Exception si ocurre un error en la configuración
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authProvider())
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/usuaris/forgot-password").permitAll()
                // 🔓 preflight
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                // 🔓 auth endpoints
                .requestMatchers("/auth/**").permitAll()
                // 🔓 recuperar contraseña
                .requestMatchers(
                        "/api/usuaris/forgot-password",
                        "/api/usuaris/reset-password"
                ).permitAll()
                // 🔓 frontend
                .requestMatchers(
                        "/*.html",
                        "/*.js",
                        "/*.css",
                        "/favicon.ico",
                        "/images/**"
                ).permitAll()
                         // 🔒 ADMIN PANEL USERS
        .requestMatchers(HttpMethod.GET, "/api/usuaris").hasRole("ADMIN")
        .requestMatchers(HttpMethod.GET, "/api/usuaris/*").hasRole("ADMIN")
        .requestMatchers(HttpMethod.POST, "/api/usuaris").hasRole("ADMIN")
        .requestMatchers(HttpMethod.PUT, "/api/usuaris/*").hasRole("ADMIN")
        .requestMatchers(HttpMethod.DELETE, "/api/usuaris/*").hasRole("ADMIN")
                // 🔥 API PROTEGIDA
                .requestMatchers("/api/**").authenticated()
                // 🔥 fallback final
                .anyRequest().permitAll()
                );

        return http.build();
    }

    /**
     * Configuración global de CORS.
     *
     * <p>
     * Permite solicitudes desde cualquier origen, método y cabecera.
     * (Configuración abierta típica en entornos de desarrollo o APIs
     * públicas)</p>
     *
     * @return configuración CORS de Spring MVC
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            /**
             * Configura los permisos CORS globales.
             *
             * @param registry registro de CORS
             */
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("*")
                        .allowedMethods("*")
                        .allowedHeaders("*");
            }
        };
    }
}
