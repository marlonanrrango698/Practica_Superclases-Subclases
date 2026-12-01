/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class UsuarioNetflix extends PersonaPrivate {
    private int idUsuario;
    private String plan;
    private double precio;
    private String estado;
    private int perfiles;

    public UsuarioNetflix() {
    }

    public UsuarioNetflix(int idUsuario, String plan, double precio, String estado, int perfiles) {
        this.idUsuario = idUsuario;
        this.plan = plan;
        this.precio = precio;
        this.estado = estado;
        this.perfiles = perfiles;
    }

    public UsuarioNetflix(int idUsuario, String plan, double precio, String estado, int perfiles, int idPersona, String nombres, String apellidos, String cedula, String direccion, String telefono, String correoElectronico, String fechaNacimiento, String genero) {
        super(idPersona, nombres, apellidos, cedula, direccion, telefono, correoElectronico, fechaNacimiento, genero);
        this.idUsuario = idUsuario;
        this.plan = plan;
        this.precio = precio;
        this.estado = estado;
        this.perfiles = perfiles;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getPerfiles() {
        return perfiles;
    }

    public void setPerfiles(int perfiles) {
        this.perfiles = perfiles;
    }
    
    
    
    
}
