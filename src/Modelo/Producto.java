/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Producto {
    private int idProducto;
    private String nombre;
    private String descripcion;
    private double precioBase;
    private int stock;
    private double iva;

    public Producto() {
    }

    public Producto(int idProducto, String nombre, String descripcion, double precioBase, int stock, double iva) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.stock = stock;
        this.iva = iva;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getIva() {
        return iva;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }

    @Override
    public String toString() {
        return "\n--- DATOS DEL PRODUCTO ---"
            + "\nID Producto: " + idProducto
            + "\nNombre: " + nombre
            + "\nDescripcion: " + descripcion
            + "\nPrecio Base: " + precioBase
            + "\nStock: " + stock
            + "\nIVA: " + iva;
    }
    
    
}
