/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.dtos;

/**
  * DTO que representa una línea de producción.
 *
 * <p>Se utiliza para transferir la información necesaria para crear o gestionar
 * una línea de producción dentro de un albarán o proceso productivo.</p>
 */
public class LiniaProduccioDTO {

    private Long productoFinalId;
    private Long usuariId;
    private int quantitat;

    public Long getProductoFinalId() { return productoFinalId; }
    public void setProductoFinalId(Long productoFinalId) { this.productoFinalId = productoFinalId; }

    public Long getUsuariId() { return usuariId; }
    public void setUsuariId(Long usuariId) { this.usuariId = usuariId; }

    public int getQuantitat() { return quantitat; }
    public void setQuantitat(int quantitat) { this.quantitat = quantitat; }
}