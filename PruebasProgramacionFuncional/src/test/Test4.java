/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

import java.util.List;
import java.util.Map;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.filtering;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.minBy;
import static java.util.stream.Collectors.maxBy;
import static java.util.stream.Collectors.teeing;
import java.util.stream.Stream;
import objetos.Persona;

/**
 *
 * @author frane
 */
public class Test4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Persona p1 = new Persona("75649521X","Pepito López",32);
        Persona p2 = new Persona("94874621T","Laura Coves",31);
        Persona p3 = new Persona("44746921V","Ana Cazorla",25);
        Persona p4 = new Persona("77846512N","Lorenzo Map",31);
        
        
        Map<Integer,List<Persona>> porEdad = Stream.of(p1,p2,p3,p4)
                .collect(groupingBy(Persona::getEdad));
        System.out.println(porEdad);
        System.out.println("---------------------------------------------------------");
        Map<Integer,List<String>> porEdadNombre = Stream.of(p1,p2,p3,p4)
                .collect(groupingBy(Persona::getEdad, mapping(Persona::getNombre,toList())));
        System.out.println(porEdadNombre);
        System.out.println("---------------------------------------------------------");
        /*Map<Integer,Long> porEdadNum = Stream.of(p1,p2,p3,p4)
                .collect(groupingBy(Persona::getEdad,counting()));*/
        Map<Integer,Integer> porEdadNum = Stream.of(p1,p2,p3,p4)
                .collect(groupingBy(Persona::getEdad,collectingAndThen(counting(),Long::intValue)));
        System.out.println(porEdadNum);
        System.out.println("---------------------------------------------------------");
        Map<Integer,List<String>> porEdadNom12 = Stream.of(p1,p2,p3,p4)
                .collect(groupingBy(Persona::getEdad,
                    mapping(Persona::getNombre,
                        filtering(nom -> nom.length() < 12, toList()))));
        System.out.println(porEdadNom12);
        System.out.println("---------------------------------------------------------");
        int sumaMinMaxEdad = Stream.of(p1,p2,p3,p4)
                .map(Persona::getEdad)
                .collect(teeing(
                        minBy(Integer::compareTo),
                        maxBy(Integer::compareTo),
                        (min, max) -> min.get() + max.get()
                ));
        System.out.println(sumaMinMaxEdad);
    }
    
}
