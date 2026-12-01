/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Refrigeracion extends Producto{
    private int idRefrigeracion;
    private String fechaCaducidad;
    private String temperaturaConservacion;

    public Refrigeracion() {
    }

    public Refrigeracion(int idRefrigeracion, String fechaCaducidad, String temperaturaConservacion) {
        this.idRefrigeracion = idRefrigeracion;
        this.fechaCaducidad = fechaCaducidad;
        this.temperaturaConservacion = temperaturaConservacion;
    }

    public Refrigeracion(int idRefrigeracion, String fechaCaducidad, String temperaturaConservacion, int idProducto, String nombre, String descripcion, double precioBase, int stock, double iva) {
        super(idProducto, nombre, descripcion, precioBase, stock, iva);
        this.idRefrigeracion = idRefrigeracion;
        this.fechaCaducidad = fechaCaducidad;
        this.temperaturaConservacion = temperaturaConservacion;
    }

    public int getIdRefrigeracion() {
        return idRefrigeracion;
    }

    public void setIdRefrigeracion(int idRefrigeracion) {
        this.idRefrigeracion = idRefrigeracion;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getTemperaturaConservacion() {
        return temperaturaConservacion;
    }

    public void setTemperaturaConservacion(String temperaturaConservacion) {
        this.temperaturaConservacion = temperaturaConservacion;
    }

    
    
    
    @Override
    public String toString() {
        return "\n--- DATOS DE REFRIGERACION ---"
        + super.toString()
        + "\nID Refrigeracion: " + idRefrigeracion
        + "\nFecha Caducidad: " + fechaCaducidad
        + "\nTemperatura Conservacion: " + temperaturaConservacion;
    }


    
    
    
}
