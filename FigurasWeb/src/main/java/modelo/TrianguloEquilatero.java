/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author jmas
 */
public class TrianguloEquilatero extends Figura{
    private double base;
    private double altura;

    public TrianguloEquilatero(double base, double altura, String color) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public String getNom() {
        return "Triangulo Equilatero";
    }

    @Override
    public double getPerimetre() {
        return base * 3;
    }

    @Override
    public double getArea() {

        return base * altura / 2;
    }

    @Override
    public String toString() {
        return "Triangulo Equilatero[" + "base=" + base + ", altura=" + altura + ']';
    }
    
    
    
}
