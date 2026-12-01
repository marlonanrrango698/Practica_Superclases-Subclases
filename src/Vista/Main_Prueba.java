/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Modelo.Cliente;
import Modelo.Refrigeracion;


/**
 *
 * @author User
 */
public class Main_Prueba {
    public static void main(String[ ]args){
        
        Cliente c1= new Cliente(1, "0", 1, "Marlon Alexis", "Anrrango Cuaspud", "1005444698", "Ibarra", "0978861713", "marlonanrrango1759@gmail.com", "06/08/2003", "Masculino");
        
        Refrigeracion p1= new Refrigeracion(1, "01/12/2026", "-25°", 1, "Camarones costa", "Camarones IQF", 4.50, 20, 0);
        
        System.out.println( c1.toString());
        System.out.println(p1.toString());
    }
        
}
