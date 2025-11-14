/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

import static java.util.Comparator.comparing;
import java.util.List;
import java.util.Map;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.maxBy;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;
import java.util.stream.Stream;
import objetos.Persona;

/**
 *
 * @author frane
 */
public class Test5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Persona p1 = new Persona("75649521X","Pepito López",32);
        Persona p2 = new Persona("94874621T","Laura Coves",31);
        Persona p3 = new Persona("44746921V","Ana Cazorla",25);
        Persona p4 = new Persona("77846512N","Lorenzo Map",31);
        
        List<String> nombresMayoresDe30 = Stream.of(p1,p2,p3,p4)
                .filter(p -> p.getEdad() > 30)
                .map(Persona::getNombre)
                .collect(toList());
        System.out.println(nombresMayoresDe30);
        System.out.println("----------------------------------------------------------");
        Map<String,Integer> dniEdadMas30 = Stream.of(p1,p2,p3,p4)
                .filter(p -> p.getEdad() > 30)
                .collect(toMap(Persona::getDni, Persona::getEdad));
        dniEdadMas30.forEach((dni, edad) -> System.out.println(dni + ": " + edad));
        System.out.println("----------------------------------------------------------");
        String resultado = Stream.of(p1,p2,p3,p4)
                .collect(collectingAndThen(
                        maxBy(comparing(Persona::getEdad)),
                        p -> p.map(Persona::getNombre).orElse("---")));
        System.out.println(resultado);
        System.out.println("----------------------------------------------------------");
    }
    
}
