/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jmas
 */
public class Rectangulo extends Figura{
    private double base;
    private double altura;

    public Rectangulo(double base, double altura, String color) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public String getNom() {
        return "Rectangulo";
    }

    @Override
    public double getPerimetre() {
        return 2*base + 2*altura;
    }

    @Override
    public double getArea() {
        return base * altura;
    }

    @Override
    public String toString() {
        return "Rectangulo[" + "base=" + base + ", altura=" + altura + ']';
    }
    
    
}
