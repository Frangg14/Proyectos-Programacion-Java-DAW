/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coleccions;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author frane
 */
public class ConjuntsInterseccio {
        public static <T> Set<T> interseccio(Set<T> conjunt1, Set<T> conjunt2){
        Set<T> copia = new HashSet<>(conjunt1);
        copia.retainAll(conjunt2);
        return copia;
    }
    
    public static <T> Set<T> interseccio2(Set<T>... conjunts){
        
        if(conjunts.length == 0) return new HashSet<>();
        HashSet<T> resultat = new HashSet<>(conjunts[0]);
        for(Set<T> conjunt: conjunts){
            resultat.retainAll(conjunt);
        }
        return resultat;
    }
}
