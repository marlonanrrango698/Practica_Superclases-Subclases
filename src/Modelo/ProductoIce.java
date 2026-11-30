/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class ProductoIce extends Producto {
    private int codSelloFiscal;
    private String gradAlcohol;
    private String gradoAzucar;
    private double ice;

    public ProductoIce() {
    }

    public ProductoIce(int codSelloFiscal, String gradAlcohol, String gradoAzucar, double ice) {
        this.codSelloFiscal = codSelloFiscal;
        this.gradAlcohol = gradAlcohol;
        this.gradoAzucar = gradoAzucar;
        this.ice = ice;
    }

    public ProductoIce(int codSelloFiscal, String gradAlcohol, String gradoAzucar, double ice, int idProducto, String nombre, String descripcion, double precioBase, int stock, double iva) {
        super(idProducto, nombre, descripcion, precioBase, stock, iva);
        this.codSelloFiscal = codSelloFiscal;
        this.gradAlcohol = gradAlcohol;
        this.gradoAzucar = gradoAzucar;
        this.ice = ice;
    }

    public int getCodSelloFiscal() {
        return codSelloFiscal;
    }

    public void setCodSelloFiscal(int codSelloFiscal) {
        this.codSelloFiscal = codSelloFiscal;
    }

    public String getGradAlcohol() {
        return gradAlcohol;
    }

    public void setGradAlcohol(String gradAlcohol) {
        this.gradAlcohol = gradAlcohol;
    }

    public String getGradoAzucar() {
        return gradoAzucar;
    }

    public void setGradoAzucar(String gradoAzucar) {
        this.gradoAzucar = gradoAzucar;
    }

    public double getIce() {
        return ice;
    }

    public void setIce(double ice) {
        this.ice = ice;
    }
    
    
    
}
