/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package llista;

import java.util.List;

/**
 *
 * @author acliv
 */
public class TestLlista {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Llista<Integer> llista2a12 = Llista.range(2, 13);
        System.out.println("Llista2a12: " + llista2a12);
        System.out.println("Suma anterior: " + Llista.sum(llista2a12));
        System.out.println("Màxim: " + Llista.max(llista2a12).getAsInt());
        System.out.println("Borra els 3 primers elements: " + llista2a12.drop(3));
        System.out.println("Borra els 2 últims elements: " + llista2a12.dropRight(2));
        System.out.println("Filtra els parells: " + llista2a12.filter(x -> x % 2 == 0));
        System.out.println("Filtra els parells que no son majors que 10: " + llista2a12.filter(x -> x % 2 == 0).filterNot(x -> x > 10));
        System.out.println("Multiplica per 3 els elements: " + llista2a12.map(x -> x * 3));
        System.out.println("Dels quadrats de la llista, filtra els divisibles per 6: " + llista2a12.map(x -> (int) Math.pow(x, 2)).filter(x -> x % 6 == 0));
        System.out.println();
        Llista<String> llistaString = new Llista<>(List.of("pepe", "maria", "pepe", "antonio", "ana"));
        System.out.println("Noms: " + llistaString);
        System.out.println("Noms distints: " + llistaString.distinct());
        System.out.println("Noms distints i ordenats: " + llistaString.distinct().sorted());
        System.out.println("Llista amb longituds dels noms: " + llistaString.map(String::length));
        System.out.println("Número de lletres màxim d'un nom: " + Llista.max(llistaString.map(String::length)).getAsInt());
        System.out.println("Nom més llarg: " + llistaString.reduce("", (s1, s2) -> (s1.length() > s2.length() ? s1 : s2)));
        System.out.println("Suma de les lletres de tots els noms: " + llistaString.map(String::length).reduce(0, Integer::sum));
        System.out.println("Suma de les lletres de tots els noms: " + Llista.sum(llistaString.map(String::length)));
        System.out.println();
        Llista<Llista<Integer>> llistaLlistes = new Llista<>(
                List.of(
                        new Llista<>(List.of(3, 9, 7)),
                        new Llista<>(List.of(1, 4)),
                        new Llista<>(List.of(7, 2))
                )
        );
        
        System.out.println("Llista de llistes: " + llistaLlistes);
        System.out.println("Longitud de subllistes: " + llistaLlistes.map(Llista::size));
        System.out.println("Elements multiplicats per 2: " + llistaLlistes.map(sl -> sl.map(x -> x * 2)));
        System.out.println("Elements multiplicats per 2 i aplanats: " + llistaLlistes.flatMap(sl -> sl.map(x -> x * 2)));
        System.out.println("Elemens originals aplanats: " + llistaLlistes.flatMap(x -> x));
        System.out.println("Llista amb la suma de cada subllista: " + llistaLlistes.map(Llista::sum));
    }
    
}
