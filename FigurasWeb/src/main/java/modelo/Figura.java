/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/**
 *
 * @author jmas
 */
public abstract class Figura {

    private String color;

    public Figura(String color) {
        this.color = color;
    }

    public abstract String getNom();

    public abstract double getPerimetre();

    public abstract double getArea();

    public String getColor() {
        return color;
    }
    
}
