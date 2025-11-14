/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

import java.util.stream.Stream;
import objetos.Persona;

/**
 *
 * @author frane
 */
public class Test6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Persona p1 = new Persona("78457415X","Pere",13);
        Persona p2 = new Persona("12487482T","Ana",22);
        Persona p3 = new Persona("874569884D","Laura",19);
        Persona p4 = new Persona("27316372V","Pedro",35);
        Persona p5 = new Persona("44514996G", "Marc", 18);
        Persona p6 = new Persona("87445792J","Raquel",23);
        
        System.out.println(
                Stream.of(p1,p2,p3,p4,p5,p6)
                    .filter(p -> p.getEdad() > 20)
                    .map(Persona::getNombre)
                    .map(String::toUpperCase)
                    .findFirst()
                    .orElse("NO ENCONTRADO")
        );
        
        System.out.println(
                Stream.of(p1,p2,p3,p4,p5)
                    .parallel()
                    .filter(p -> p.getEdad() > 20)
                    .map(Persona::getNombre)
                    .map(String::toUpperCase)
                    .findAny()
                    .orElse("NO ENCONTRADO")
        );
        System.out.println("-----------------------------------------");
        System.out.println("-----------------------------------------");
        System.out.println("Suma edades: ");
        System.out.println("No paralelo");
        int sumaEdades = Stream.of(p1,p2,p3,p4,p5,p6)
                .map(Persona::getEdad)
                .reduce(0, Integer::sum);
        System.out.println(sumaEdades);
        System.out.println("-----------------------------------------");
        System.out.println("Paralelo");
        int sumaEdParalelo = Stream.of(p1,p2,p3,p4,p5,p6)
                .parallel()
                .map(Persona::getEdad)
                .reduce(0, Integer::sum,Integer::sum);
        System.out.println(sumaEdParalelo);
    }
    
}
