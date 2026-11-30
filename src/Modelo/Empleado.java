/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Empleado extends PersonaPrivate {
    private int idEmpleado;
    private String turno;
    private String cargo;
    private String sucursal;

    public Empleado() {
    }

    public Empleado(int idEmpleado, String turno, String cargo, String sucursal) {
        this.idEmpleado = idEmpleado;
        this.turno = turno;
        this.cargo = cargo;
        this.sucursal = sucursal;
    }

    public Empleado(int idEmpleado, String turno, String cargo, String sucursal, int idPersona, String nombres, String apellidos, String cedula, String direccion, String telefono, String correoElectronico, String fechaNacimiento, String genero) {
        super(idPersona, nombres, apellidos, cedula, direccion, telefono, correoElectronico, fechaNacimiento, genero);
        this.idEmpleado = idEmpleado;
        this.turno = turno;
        this.cargo = cargo;
        this.sucursal = sucursal;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }
    
    
    
    
}
