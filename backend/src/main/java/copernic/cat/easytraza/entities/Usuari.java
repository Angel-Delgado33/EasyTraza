/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import copernic.cat.easytraza.enums.UsuariRol;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Entidad que representa un usuario del sistema.
 *
 * <p>Un usuario puede tener distintos roles definidos en {@link UsuariRol}
 * y se utiliza para la autenticación, autorización y trazabilidad de acciones
 * dentro del sistema.</p>
 */
@Entity
public class Usuari {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombreCompleto;

    @Column(unique = true)
    @Email(message = "Email no válido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @JsonIgnore
    @NotBlank(message = "La contraseña es obligatoria")
    private String password;

    @Enumerated(EnumType.STRING)
    private UsuariRol rol;

    public Usuari() {
    }

    public Usuari(String nombreCompleto, String email, String password, UsuariRol rol) {
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UsuariRol getRol() {
        return rol;
    }

    public void setRol(UsuariRol rol) {
        this.rol = rol;
    }
    
}
