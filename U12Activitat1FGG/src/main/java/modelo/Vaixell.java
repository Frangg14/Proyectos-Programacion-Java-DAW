/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author ciclost
 */
public class Vaixell {
    private String matricula;
    private double eslora;
    private int anyFabricacio;

    public Vaixell(String matricula, double eslora, int anyFabricacio) {
        this.matricula = matricula;
        this.eslora = eslora;
        this.anyFabricacio = anyFabricacio;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setEslora(double eslora) {
        this.eslora = eslora;
    }

    public void setAnyFabricacio(int anyFabricacio) {
        this.anyFabricacio = anyFabricacio;
    }
    
    

    public String getMatricula() {
        return matricula;
    }

    public double getEslora() {
        return eslora;
    }

    public int getAnyFabricacio() {
        return anyFabricacio;
    }

    public double getFactor() {
        return this.getEslora() * 10;
    }

    @Override
    public String toString() {
        return "Vaixell{" + "matricula=" + matricula + ", eslora=" + eslora + ", anyFabricacio=" + anyFabricacio + '}';
    }
    
    public static Vaixell buscar(ArrayList<Vaixell> vaixells, String matricula){
        for (Vaixell vaixell : vaixells) {
            if(vaixell.getMatricula().equals(matricula)){
                return vaixell;
            }
        }
        return null;
    }
}
