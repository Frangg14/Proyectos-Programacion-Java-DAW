/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.averagingInt;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.minBy;
import static java.util.stream.Collectors.summingInt;
import static java.util.stream.Collectors.toMap;
import static java.util.stream.Collectors.toSet;
import java.util.stream.Stream;
import objetos.Persona;

/**
 *
 * @author frane
 */
public class Test3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Persona p1 = new Persona("75649521X","Pepito López",32);
        Persona p2 = new Persona("94874621T","Laura Coves",31);
        Persona p3 = new Persona("44746921V","Ana Cazorla",25);
        
        Map<String,String> dniNom = Stream.of(p1,p2,p3)
                .collect(toMap(p -> p.getDni(), p -> p.getNombre()));
        
        System.out.println(dniNom);
        System.out.println("-----------------------------------------------");
        Double mediaEdades = Stream.of(p1,p2,p3)
                .collect(averagingInt(Persona::getEdad));
        System.out.println(mediaEdades);
        System.out.println("-----------------------------------------------");
        int sumaEdades = Stream.of(p1,p2,p3)
                .collect(summingInt(Persona::getEdad));
        System.out.println(sumaEdades);
        System.out.println("-----------------------------------------------");
        Optional<Persona> min = Stream.of(p1,p2,p3)
                .collect(minBy((una, otra) -> una.getEdad() - otra.getEdad()));
        Optional<Persona> min2 = Stream.of(p1,p2,p3)
                .collect(minBy(Comparator.comparingInt(Persona::getEdad)));
        System.out.println(min);
        System.out.println(min2);
        System.out.println("-----------------------------------------------");
        Map<Integer,Set<Persona>> agruparPorLetra = Stream.of(p1,p2,p3)
                .collect(groupingBy(p -> p.getNombre().length(), toSet()));
        System.out.println(agruparPorLetra);
        Map<Integer,Long> agrupadosPorLetraCuantos = Stream.of(p1,p2,p3)
                .collect(groupingBy(p -> p.getNombre().length(), counting()));
        System.out.println(agrupadosPorLetraCuantos);
        Map<Integer,Double> agrupadosPorLetraYEdad = Stream.of(p1,p2,p3)
                .collect(groupingBy(p -> p.getNombre().length(),
                        averagingInt(Persona::getEdad)));
        System.out.println(agrupadosPorLetraYEdad);
        System.out.println("-----------------------------------------------");
        Persona p4 = new Persona("77846512N","Lorenzo Map",31);
        Map<Boolean,List<Persona>> mayoresDe30 = Stream.of(p1,p2,p3,p4)
                .collect(Collectors.partitioningBy(p -> p.getEdad() > 30));
        System.out.println(mayoresDe30);
        Map<Boolean,List<Persona>> comienzanPor7 = Stream.of(p1,p2,p3,p4)
                .collect(Collectors.partitioningBy(p -> p.getDni().startsWith("7")));
        System.out.println(comienzanPor7);
        Function<Integer,Predicate<Persona>> mayorDe = i -> p -> p.getEdad() > i;
        Map<Boolean,List<Persona>> mayoresDe = Stream.of(p1,p2,p3,p4)
                .collect(Collectors.partitioningBy(mayorDe.apply(30)));
        System.out.println(mayoresDe);
    }
    
}
