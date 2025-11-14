/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 *
 * @author ciclost
 */
public class Ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Function<Predicate<String>,Function<List<String>>> filtrador;
        
        final var filtradorA = filtrador.apply(s -> s.toLowerCase().contains("a"));
    }
    
}
