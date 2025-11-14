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
public class TestMap {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Stream.of(15,4,8,1,-5)
                .map(n -> n*2)
                .forEach(System.out::println);
        System.out.println();
        
        Persona p1 = new Persona("75649521X","Pepito López",32);
        Persona p2 = new Persona("94874621T","Laura Coves",31);
        Persona p3 = new Persona("44746921V","Ana Cazorla",25);
        
        Stream.of(p1,p2,p3)
                .map(Persona::getDni)
                .forEach(System.out::println);
        System.out.println();
        
        Stream.of(p1,p2,p3)
                .map(Persona::getDni)
                .map(StringBuilder::new)
                .map(StringBuilder::reverse)
                .forEach(System.out::println);
        System.out.println();
        
        Stream.of(15,4,8,1,-5)
                .mapToInt(n -> n*2)
                .max()
                .ifPresent(System.out::println);
        System.out.println();
        
        Stream.of(p1,p2,p3)
                .mapToInt(Persona::getEdad)
                .average()
                .ifPresent(System.out::println);
        System.out.println();
        
        System.out.println(Stream.of(p1,p2,p3)
                .mapToInt(Persona::getEdad)
                .summaryStatistics()
        );
    }
    
}
