/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author frane
 */
public class Cachalote extends Cetaceo{
    private double peso;

    public Cachalote(double peso, int longitud, String nombre, int edad) {
        super(longitud, nombre, edad);
        this.peso = peso;
    }
    
    @Override
    public String getTipus() {
        return "Cachalote";
    }

    @Override
    public String toString() {
        return super.toString() + ", peso=" + peso;
    }
}
