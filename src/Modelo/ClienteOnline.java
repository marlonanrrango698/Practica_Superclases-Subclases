/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class ClienteOnline extends PersonaPrivate{
    private int idClinteOnline;
    private String nombreUsuario;
    private String direccionEnvio;
    private String descuento;
    
    
    // CONSTRUCTORES
    public ClienteOnline(){
        super();
    }

    public ClienteOnline(int idClinteOnline, String nombreUsuario, String direccionEnvio, String descuento) {
        this.idClinteOnline = idClinteOnline;
        this.nombreUsuario = nombreUsuario;
        this.direccionEnvio = direccionEnvio;
        this.descuento = descuento;
    }

    public ClienteOnline(int idClinteOnline, String nombreUsuario, String direccionEnvio, String descuento, int idPersona, String nombres, String apellidos, String cedula, String direccion, String telefono, String correoElectronico, String fechaNacimiento, String genero) {
        super(idPersona, nombres, apellidos, cedula, direccion, telefono, correoElectronico, fechaNacimiento, genero);
        this.idClinteOnline = idClinteOnline;
        this.nombreUsuario = nombreUsuario;
        this.direccionEnvio = direccionEnvio;
        this.descuento = descuento;
    }

    public int getIdClinteOnline() {
        return idClinteOnline;
    }

    public void setIdClinteOnline(int idClinteOnline) {
        this.idClinteOnline = idClinteOnline;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public String getDescuento() {
        return descuento;
    }

    public void setDescuento(String descuento) {
        this.descuento = descuento;
    }
          
    
}
