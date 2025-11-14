/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pair;

/**
 *
 * @author jmas
 */
public class TestPair {
    public static void main(String[] args) {
        Pair<String,Double> p1 = new Pair<>("Pepe", 3.25);
        System.out.println(p1);
        System.out.println(p1.getFirst());
        System.out.println(p1.getSecond());
        System.out.println(p1.swap());
        System.out.println(p1.swap().swap());
        System.out.println();
        // Volem crear una tupla de 3 elements String, Integer i Double
        Pair<String, Pair<Integer,Double>> sid1 = new Pair("Boli", new Pair(3, 1.75));
        Pair<Pair<String,Integer>, Double> sid2 = new Pair(new Pair("Llàpis", 5), 1.25);
        System.out.println(sid1);
        System.out.println(sid2);
        
        // En la nostra API, el parámetre d'entrada ha de ser un Pair<String,Pair<Integer,Double>> ¿qué fem amb sid2?
        System.out.println(Pair.alpha(sid2));
        // I si necessitarem que el paràmetre fora Pair<Pair<String,Integer>, Double> ¿qué fem amb sid1?
        System.out.println(Pair.alphaInverse(sid1));
        System.out.println();
        
        // CONSIDEREM QUE PAIR ÉS UN BIFUNCTOR:
        
        var p2 = p1.bimap(String::toUpperCase, x -> x * 2);
        System.out.println(p2);
        
        var p3 = p1.bimap(String::length, x -> String.valueOf(x).concat("."));
        System.out.println(p3);
        
    }
}
