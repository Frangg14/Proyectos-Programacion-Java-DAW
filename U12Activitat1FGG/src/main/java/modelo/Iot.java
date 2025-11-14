/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ciclost
 */
public class Iot extends Esportiva{
    private int nombreCabines;

    public Iot(int nombreCabines, int potencia, String matricula, double eslora, int anyFabricacio) {
        super(potencia, matricula, eslora, anyFabricacio);
        this.nombreCabines = nombreCabines;
    }

    public void setNombreCabines(int nombreCabines) {
        this.nombreCabines = nombreCabines;
    }

    public int getNombreCabines() {
        return nombreCabines;
    }
    
    @Override
    public double getFactor(){
        return super.getFactor() + getNombreCabines()*10;
    }

    @Override
    public String toString() {
        return super.toString() + "| Iot{" + "nombreCabines=" + nombreCabines + '}';
    }
    
    
}
