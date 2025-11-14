/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author frane
 */
public class Pez extends CriaturaMarina{
    private String color;

    public Pez(String color, String nombre, int edad) {
        super(nombre, edad);
        this.color = color;
    }
    
    public void esconder(){
        System.out.println("El pez se está escondiendo");
    }

    @Override
    public String getTipus() {
        return "Pez";
    }

    @Override
    public String toString() {
        return super.toString() + ", color=" + color;
    }

    @Override
    public void alimentar() {
        System.out.println("Pez alimentándose.");
    }

    @Override
    public void nadar() {
        System.out.println("Pez nadando en estos momentos...");
    }
    
    
}
