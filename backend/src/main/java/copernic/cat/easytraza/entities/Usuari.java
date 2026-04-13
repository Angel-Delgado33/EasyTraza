/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.entities;

import copernic.cat.easytraza.enums.UsuariRol;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 *
 * @author angel
 */
@Entity
public class Usuari {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreCompleto;

    @Enumerated(EnumType.STRING)
    private UsuariRol rol;

    //constructor
    public Usuari() {
    }

    public Usuari(String nombreCompleto, UsuariRol rol) {
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
    }

    //getters i setters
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

    public UsuariRol getRol() {
        return rol;
    }

    public void setRol(UsuariRol rol) {
        this.rol = rol;
    }

}
