package coleccions;

import java.util.Set;

public class Coleccions {


    public static void main(String[] args) {
        // 1. Crea una classe RegistreDeNotes que continga un mapa on les claus 
        // siguen els noms dels estudiants i els valors siguen llistes de qualificacions. 
        // El mapa ha d'estar ordenat alfabèticament segons el nom dels estudiants.
        // Implementa mètodes per a afegir qualificacions a un estudiant, obtindre la mitjana 
        // de qualificacions d'un estudiant i obtindre la mitjana general de tots els estudiants.
        
        // 2. Crea una classe ConjuntInterseccio que continga un mètode per a trobar la intersecció 
        // de diversos conjunts. El mètode ha de prendre un nombre variable de conjunts i retornar 
        // un conjunt que continga els elements comuns a tots els conjunts. (més senzill 2 conjunts)
        
        // 3. Implementa una funció per a trobar les paraules més freqüents en text
        // Per ordre d'aparició. Fes ús del mapa més adequat.
        
        /*
        String text = "Aquest és un exemple de text i un exemple de paraules freqüents de frase";
        
        System.out.println(ParaulesFrequentsSolucio.trobarParaulesFrequents(text));*/
        
        var intersectats = ConjuntsInterseccio.interseccio(Set.of("hola", "dos", "adiós"), Set.of("dos", "hola"));
        var intersectats2 = ConjuntsInterseccio.interseccio2(Set.of("hola", "dos", "adiós"), Set.of("adiós", "hola"), Set.of("dos", "hola"));
        
        System.out.println(intersectats);
        System.out.println(intersectats2);
        
        RegistreDeNotes classe = new RegistreDeNotes();
        classe.afegirQualificacio("Antonio", 5);
        classe.afegirQualificacio("Antonio", 9);
        classe.afegirQualificacio("Ana", 9);
        classe.afegirQualificacio("Antonio", 7);
        
        System.out.println(classe.mitjanaQualificacionsGeneral());
        System.out.println(classe.mitjanaQualificacionsEstudiant("Antonio"));
    }
}
