/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ciclost
 */
public class Veler extends Vaixell{
    private int nombreMastelers;

    public Veler(int nombreMastelers, String matricula, double eslora, int anyFabricacio) {
        super(matricula, eslora, anyFabricacio);
        this.nombreMastelers = nombreMastelers;
    }

    public void setNombreMastelers(int nombreMastelers) {
        this.nombreMastelers = nombreMastelers;
    }
    
    

    public int getNombreMastelers() {
        return nombreMastelers;
    }

    @Override
    public double getFactor() {
        return super.getFactor() + this.getNombreMastelers() * 5;
    }

    @Override
    public String toString() {
        return super.toString() + "| Veler{" + "nombreMastelers=" + nombreMastelers + '}';
    }
    
    
}
