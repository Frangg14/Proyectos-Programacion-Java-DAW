/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author frane
 */
public class Delfin extends Cetaceo{
    private String especie;

    public Delfin(String especie, int longitud, String nombre, int edad) {
        super(longitud, nombre, edad);
        this.especie = especie;
    }
    
    @Override
    public String getTipus() {
        return "Delfín";
    }

    @Override
    public String toString() {
        return super.toString() + ", especie=" + especie;
    }
}
