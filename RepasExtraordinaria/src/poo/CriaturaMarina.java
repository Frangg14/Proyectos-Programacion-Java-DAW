/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

/**
 *
 * @author frane
 */
public abstract class CriaturaMarina {
    private String nombre;
    private int edad;

    public CriaturaMarina(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public abstract void alimentar();
    public abstract String getTipus();
    public abstract void nadar();
    
    @Override
    public String toString() {
        return getTipus() + ": nombre=" + nombre + ", edad=" + edad;
    }
    
}
