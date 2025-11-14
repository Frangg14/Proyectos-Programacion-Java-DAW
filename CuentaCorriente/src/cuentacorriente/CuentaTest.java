/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuentacorriente;

/**
 *
 * @author frane
 */
public class CuentaTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CuentaCorriente c1 = new CuentaCorriente("000000000", "Pepe Gotera", 0.0);
        CuentaCorriente c2 = new CuentaCorriente("111111111", 25);
        
        System.out.println(c1.mostrarInformacion());
        System.out.println(c2.mostrarInformacion());
    }
    
}
