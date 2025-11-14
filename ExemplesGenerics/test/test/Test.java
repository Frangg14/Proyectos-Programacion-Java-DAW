/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package test;

import tad.Llista;
import tad.Node;
import java.util.Date;
import metodes.Metodes;

/**
 *
 * @author acliv
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1.- Mètodes
        
        Metodes.imprimir("hola");
        Metodes.imprimir(3.25);
        Metodes.<Integer>imprimir(5);
        // Si indiquem el tipus d'entrada al mètode filtrem errors.
        // Metodes.<Double>imprimir(5);
        
        Metodes.imprimir(5.25f, (byte)2);
        Metodes.<Integer,Double>imprimir(3, 5.21);
        
        System.out.println(Metodes.elPrimer(new Integer[4]));
        System.out.println(Metodes.elPrimer(new Integer[]{3,6,5,2}));
        System.out.println(Metodes.elPrimer(new String[]{"a","ab","abc","abcd"}));
        System.out.println(Metodes.elPrimer(new Date[]{new Date(),null,null}));
        System.out.println("------------------------------------------");
        
        // 2.- Classes
        Llista<Double> valors = new Llista<>(new Node<>(3.5));
        valors.afegirAlFinal(19.25);
        valors.afegirAlFinal(1.93);
        valors.afegirAlFinal(0.1);
        valors.mostrar();
        System.out.println();
        valors.eliminarUltim();
        valors.mostrar();
        System.out.println();
        
        
        Llista<String> llista = new Llista<>(new Node<>("Aigua"));
        llista.afegirAlFinal("Llet");
        llista.afegirAlFinal("Carlotes");
        llista.afegirAlFinal("Lletuga");
        llista.mostrar();
        System.out.println();
        System.out.println("Eliminat: " + llista.eliminarPrimer());
        System.out.println("Eliminat: " + llista.eliminarPrimer());
        //System.out.println("Eliminat: " + llista.eliminarPrimer());
        //System.out.println("Eliminat: " + llista.eliminarPrimer());
        //System.out.println("Eliminat: " + llista.eliminarPrimer());

        llista.mostrar();
        
        System.out.println();
        llista.afegirAlFinal("Cereals");
        llista.afegirAlFinal("Bolets");
        llista.mostrar();
        System.out.println("Eliminat: " + llista.eliminarUltim());
        System.out.println("Eliminat: " + llista.eliminarUltim());
        //System.out.println("Eliminat: " + llista.eliminarUltim());
        //System.out.println("Eliminat: " + llista.eliminarUltim());
        //System.out.println("Eliminat: " + llista.eliminarUltim());
        //System.out.println("Eliminat: " + llista.eliminarUltim());
        //System.out.println("Eliminat: " + llista.eliminarPrimer());
        llista.mostrar();
        
        System.out.println("------------------------------------------");
        
        
    }
    
}
