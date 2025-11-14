/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ciclost
 */
public class Esportiva extends Vaixell{
    private int potencia;

    public Esportiva(int potencia, String matricula, double eslora, int anyFabricacio) {
        super(matricula, eslora, anyFabricacio);
        this.potencia = potencia;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }
    
    public double getFactor(){
        return super.getFactor() + this.getPotencia()/2;
    }

    @Override
    public String toString() {
        return super.toString() + "| Esportiva{" + "potencia=" + potencia + '}';
    }
    
    
}
