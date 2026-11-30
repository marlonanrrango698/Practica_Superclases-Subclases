/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Limpieza extends Producto {
    private int idLimpieza;
    private String marca;
    private String garantia;
    private String descuento;

    public Limpieza() {
    }

    public Limpieza(int idLimpieza, String marca, String garantia, String descuento) {
        this.idLimpieza = idLimpieza;
        this.marca = marca;
        this.garantia = garantia;
        this.descuento = descuento;
    }

    public Limpieza(int idLimpieza, String marca, String garantia, String descuento, int idProducto, String nombre, String descripcion, double precioBase, int stock, double iva) {
        super(idProducto, nombre, descripcion, precioBase, stock, iva);
        this.idLimpieza = idLimpieza;
        this.marca = marca;
        this.garantia = garantia;
        this.descuento = descuento;
    }

    public int getIdLimpieza() {
        return idLimpieza;
    }

    public void setIdLimpieza(int idLimpieza) {
        this.idLimpieza = idLimpieza;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getGarantia() {
        return garantia;
    }

    public void setGarantia(String garantia) {
        this.garantia = garantia;
    }

    public String getDescuento() {
        return descuento;
    }

    public void setDescuento(String descuento) {
        this.descuento = descuento;
    }
    
    
    
}
