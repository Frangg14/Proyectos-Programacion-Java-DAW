/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package daw.fraccion;

import java.math.BigInteger;

public class Fraccion {
    
    //ATRIBUTOS
    private int numerador;
    private int denominador;
    
    //MÉTODOS CONSTRUCTORES
    public Fraccion(int numerador, int denominador){
        this.numerador = numerador;
        this.denominador = denominador;
    }
    
    public Fraccion(int numerador){
        this(numerador, 1);
    }
    
    public Fraccion(){
        this(0);
    }

    
    
    // public Fraccion(double decimal) --> pasar a fracción de denominador 10^x
    public Fraccion(double decimal){
        this.denominador = 1;
        while(decimal % 1 != 0){
            decimal *= 10;
            this.denominador *= 10;
        }
        this.numerador = (int) decimal;
    }
    
    public Fraccion(Fraccion f){
        this(f.numerador,f.denominador);
    }
    
    
    //MÉTODOS DE CLASE
    public static Fraccion sumar(Fraccion f1, Fraccion f2){
        return f1.mas(f2);
    }
    
    public static Fraccion restar(Fraccion f1, Fraccion f2){
        return f1.menos(f2);
    }
    
    //MÉTODOS DE INSTANCIA
    public Fraccion mas(Fraccion f){
        int num = this.numerador * f.denominador + this.denominador * f.numerador;
        int den = this.denominador * f.denominador;
        return new Fraccion(num,den);
    }
    
    public int getNumerador() {
        return numerador;
    }

    public int getDenominador() {
        return denominador;
    }
    
    // Método "mas" con entrada un entero
    public Fraccion mas(int entero){
        return this.mas(new Fraccion(entero));
    }
    
    //Método "mas" con entrada un decimal
    public Fraccion mas(double decimal){
        return this.mas(new Fraccion(decimal));
    }
    
    public Fraccion menos(Fraccion f){
        int num = this.numerador * f.denominador - this.denominador * f.numerador;
        int den = this.denominador * f.denominador;
        return new Fraccion(num,den);
    }
    
    // Método "menos" con entrada un entero
    public Fraccion menos(int entero){
        return this.menos(new Fraccion(entero));
    }
    
    public Fraccion por(Fraccion f){
        int num = this.numerador * f.numerador;
        int den = this.denominador * f.denominador;
        return new Fraccion(num,den);
    }
    
    public Fraccion entre(Fraccion f){
        int num = this.numerador * f.denominador;
        int den = this.denominador * f.numerador;
        return new Fraccion(num,den);
    }
    
    public Fraccion invertir(){
        return new Fraccion(this.denominador,this.numerador);
    }
    
    public Fraccion simplificar(){
        BigInteger num = new BigInteger(String.valueOf(this.numerador));
        BigInteger den = new BigInteger(String.valueOf(this.denominador));
        BigInteger mcd = num.gcd(den);
        
        return new Fraccion(this.numerador / mcd.intValue(), this.denominador / mcd.intValue());
    }
    
    public Fraccion clonar(){
        return new Fraccion(this);
    }
    
    //Metodo que convierte una fracción a double.
    public double toDouble(){
        return (double) this.numerador / this.denominador;
    }
    
    //Método que imprime por pantalla la fracción en formato entero + fraccion (numero mixto)
    public void imprimirMixto(){
        int parteEntera = (int) (this.numerador / this.denominador);
        Fraccion fraccion = this.menos(parteEntera);
        System.out.println(parteEntera +" + "+fraccion.simplificar());
    }
    
    public Fraccion getMixtoF(){
        int parteEntera = (int) (this.numerador / this.denominador);
        return this.menos(parteEntera);
    }
    
    public int getMixtoE(){
       return (int) (this.numerador / this.denominador);
    }
    
    @Override
    public String toString(){
        return this.numerador + "/" + this.denominador;
    }
    
}
