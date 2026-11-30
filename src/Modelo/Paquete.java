/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Paquete {
    private int idPaquete;
    private String cedulaPersona;
    private String nombrePersona;
    private String ApellidoPersona;
    private double peso;

    public Paquete() {
    }

    public Paquete(int idPaquete, String cedulaPersona, String nombrePersona, String ApellidoPersona, double peso) {
        this.idPaquete = idPaquete;
        this.cedulaPersona = cedulaPersona;
        this.nombrePersona = nombrePersona;
        this.ApellidoPersona = ApellidoPersona;
        this.peso = peso;
    }

    public int getIdPaquete() {
        return idPaquete;
    }

    public void setIdPaquete(int idPaquete) {
        this.idPaquete = idPaquete;
    }

    public String getCedulaPersona() {
        return cedulaPersona;
    }

    public void setCedulaPersona(String cedulaPersona) {
        this.cedulaPersona = cedulaPersona;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    public String getApellidoPersona() {
        return ApellidoPersona;
    }

    public void setApellidoPersona(String ApellidoPersona) {
        this.ApellidoPersona = ApellidoPersona;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    
}
