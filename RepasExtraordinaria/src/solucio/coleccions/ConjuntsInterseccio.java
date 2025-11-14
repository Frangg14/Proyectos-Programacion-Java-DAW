package solucio.coleccions;

import coleccions.*;
import java.util.HashSet;
import java.util.Set;

public class ConjuntsInterseccio {
    //Crea una classe ConjuntInterseccio que continga un mètode per a trobar la intersecció 
        // de diversos conjunts. El mètode ha de prendre un nombre variable de conjunts i retornar 
        // un conjunt que continga els elements comuns a tots els conjunts. (més senzill 2 conjunts)
    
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
