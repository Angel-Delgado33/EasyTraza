/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

/**
 *
 * @author angel
 */
public class ProductesMensualsDto {

    private int dia;
    private Long quantitat;

    public ProductesMensualsDto() {
    }

    public ProductesMensualsDto(int dia, Long quantitat) {
        this.dia = dia;
        this.quantitat = quantitat;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public Long getQuantitat() {
        return quantitat;
    }

    public void setQuantitat(Long quantitat) {
        this.quantitat = quantitat;
    }
}
