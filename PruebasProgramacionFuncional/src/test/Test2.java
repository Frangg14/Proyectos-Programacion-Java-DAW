/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import objetos.Turista;
import objetos.Viaje;

/**
 *
 * @author frane
 */
public class Test2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Viaje v1 = new Viaje("Mallorca",7);
        Viaje v2 = new Viaje("Roma",10);
        Viaje v3 = new Viaje("Paris",8);
        Viaje v4 = new Viaje("Valencia",3);
        Turista t1 = new Turista(Arrays.asList(v1,v3),"78459874X","David Tibor",28);
        Turista t2 = new Turista(Arrays.asList(v2,v4),"95415258Q","Laura Méndez",32);
        
        List<Turista> turistas = new ArrayList<>(Arrays.asList(t1,t2));
        
        //Sin flatMap
        /*turistas.stream()
                .map(v -> v.getViajes())
                .forEach(System.out::println);
        //No imprime nada entendible*/
        
        turistas.stream()
                .map(t -> t.getViajes())
                .flatMap(lv -> lv.stream())
                .map(v -> v.getDestino())
                .forEach(System.out::println);
        System.out.println();
        
        int totalDias = turistas
                .stream()
                .map(Turista::getViajes)
                .flatMap(List::stream)
                .mapToInt(Viaje::getDias)
                .sum();
        System.out.println(totalDias + "\n");
        
        int reduce = turistas.stream()
                .map(Turista::getViajes)
                .flatMap(List::stream)
                .map(Viaje::getDias)
                .reduce(0, Integer::sum);
        System.out.println(reduce + "\n");
        
        turistas.stream()
                .map(Turista::getViajes)
                .map(List::stream)
                .map(ls -> ls.map(Viaje::getDias))
                .map(sd -> sd.reduce(0,Integer::sum))
                .forEach(System.out::println);
    }
    
}
