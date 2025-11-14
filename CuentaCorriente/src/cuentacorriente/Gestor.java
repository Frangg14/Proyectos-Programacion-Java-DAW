/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentacorriente;

/**
 *
 * @author frane
 */
public class Gestor {
    private String nombre;
    private int telefono;
    private double importeMaximo;

    public Gestor(String nombre, int telefono, double importeMaximo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.importeMaximo = importeMaximo;
    }

    public Gestor(String nombre, int telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.importeMaximo = 10000.0;
    }
    
    public Gestor(Gestor g){
        this(g.nombre, g.telefono, g.importeMaximo);
    }

    public int getTelefono() {
        return this.telefono;
    }
    
    public void mostrarInformacion(){
        System.out.println("Nom: " + this.nombre);
        System.out.println("Telèfon: " + this.telefono);
        System.out.println("Import màxim: " + this.importeMaximo);
    }
    
}
