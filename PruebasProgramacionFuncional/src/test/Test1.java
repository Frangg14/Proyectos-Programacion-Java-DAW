/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

import java.util.Comparator;
import static java.util.Comparator.comparing;
import java.util.function.Function;
import java.util.stream.Stream;
import objetos.Persona;

/**
 *
 * @author frane
 */
public class Test1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Persona p1 = new Persona("75649521X","Pepito López",32);
        Persona p2 = new Persona("94874621T","Laura Coves",31);
        Persona p3 = new Persona("44746921V","Ana Cazorla",25);
        
        System.out.println("Ordenar por DNI: ");
        Stream.of(p1,p2,p3)
                .sorted((a,b) -> a.getDni().compareTo(b.getDni()))
                .forEach(System.out::println);
        System.out.println("--------------------------------");
        
        System.out.println("Ordenar por edad: ");
        Stream.of(p1,p2,p3)
                .sorted((a,b) -> a.getEdad() - b.getEdad())
                .forEach(System.out::println);
        System.out.println("--------------------------------");
        
        //Otra manera de ordenar por edad
       System.out.println("Otra manera de ordenar por edad: ");
       Stream.of(p1,p2,p3)
               .sorted(Comparator.comparingInt(Persona::getEdad))
               .forEach(System.out::println);
       System.out.println("--------------------------------");
       
       //Comparar por edad y dni
        System.out.println("Comparar por edad y dni: ");
        Function<Persona,Integer> porEdad = p -> p.getEdad();
        Function<Persona,String> porDni = p -> p.getDni();
        Stream.of(p1,p2,p3)
                .sorted(comparing(porEdad).thenComparing(porDni))
                .forEach(System.out::println);
    }
    
}
