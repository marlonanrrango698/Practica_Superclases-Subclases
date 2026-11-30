/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class ProductoOnline extends Producto {
    private int idOnline;
    private double peso;
    private double longitud;
    private String color;
    private String categoria;

    // CONSTRUCTORES
    public ProductoOnline() {
    }

    public ProductoOnline(int idOnline, double peso, double longitud, String color, String categoria) {
        this.idOnline = idOnline;
        this.peso = peso;
        this.longitud = longitud;
        this.color = color;
        this.categoria = categoria;
    }

    public ProductoOnline(int idOnline, double peso, double longitud, String color, String categoria, int idProducto, String nombre, String descripcion, double precioBase, int stock, double iva) {
        super(idProducto, nombre, descripcion, precioBase, stock, iva);
        this.idOnline = idOnline;
        this.peso = peso;
        this.longitud = longitud;
        this.color = color;
        this.categoria = categoria;
    }

    public int getIdOnline() {
        return idOnline;
    }

    public void setIdOnline(int idOnline) {
        this.idOnline = idOnline;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    
    
}
