/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author frane
 */
public class Cetaceo extends CriaturaMarina{
    private int longitud;

    public Cetaceo(int longitud, String nombre, int edad) {
        super(nombre, edad);
        this.longitud = longitud;
    }
    
    public void respirar(){
        System.out.println("El cetáceo está respirando");
    }
    
    @Override
    public String getTipus() {
        return "Cetaceo";
    }

    @Override
    public void alimentar() {
        System.out.println("Ahora esta alimentádonse de peces.");
    }

    @Override
    public void nadar() {
        System.out.println("Nadando...");
    }

    @Override
    public String toString() {
        return super.toString() + ", longitud=" + longitud;
    }
    
    
}
