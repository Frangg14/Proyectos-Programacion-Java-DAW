/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package streams;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.toList;

public class Enunciado {
    
    public static void main(String[] args) {
        // 1. Imprimir els noms de totes les ciutats:
        System.out.println("1. Imprimir els noms de totes les ciutats:");
        String nomCiudades = CiutatDAO.getAll()
                .stream()
                .map(Ciutat::getNom)
                .collect(Collectors.joining(", "));
        System.out.println(nomCiudades);
        System.out.println("----------------------------------------------");
        // 2. Imprimir la temperatura màxima més alta de totes les ciutats:
        System.out.println("2. Imprimir la temperatura màxima més alta de totes les ciutats:");
        CiutatDAO.getAll()
                .stream()
                .map(Ciutat::getTemperaturesMaximes)
                .flatMap(List::stream)
                .max(Comparator.naturalOrder())
                .ifPresentOrElse(t -> System.out.println("Temperatura máxima: " + t), () -> System.out.println("No hay temperatura alta"));
        System.out.println("----------------------------------------------");        
        // 3. Imprimir la mitjana de les temperatures mínimes de les ciutats de la província d'Alacant:
        System.out.printf("3. Imprimir la mitjana de les temperatures mínimes de les ciutats de la província d'Alacant:");
        CiutatDAO.getAll()
                .stream()
                .filter(c -> c.getProvincia().equals("Alacant"))
                .map(Ciutat::getTemperaturesMinimes)
                .flatMap(List::stream)
                .mapToDouble(c -> c)
                .average()
                .ifPresentOrElse(temperatura -> System.out.printf("\nMedia en la provincia de Alicante: %.2fº\n", temperatura), 
                        () -> System.out.println("No hay una temperatura minima")
                );
         System.out.println("----------------------------------------------");          
        // 4. Obtindre una llista amb la suma de temperatures màximes de cada ciutat
        System.out.println("4. Obtindre una llista amb la suma de temperatures màximes de cada ciutat");
        final List<Double> tempMax = CiutatDAO.getAll()
                .stream()
                .map(Ciutat::getTemperaturesMaximes)
                .map(List::stream)
                .map(m -> m.reduce(0.0, Double::sum))
                .toList();
        System.out.println(tempMax);
        System.out.println("----------------------------------------------"); 
        // 5. Obtindre un String amb totes les provincies (separades per comes) sense duplicats i ordenades de la Z a la A:
        System.out.println("5. Obtindre un String amb totes les provincies (separades per comes) sense duplicats i ordenades de la Z a la A:");
        String provincias = CiutatDAO.getAll()
                .stream()
                .map(Ciutat::getProvincia)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.joining(", "));
        System.out.println(provincias);
        System.out.println("----------------------------------------------");                
        // 6. Obtindre un mapa on la clau siga el nom de ciutat i el valor la temperatura mínima més baixa d'eixa ciutat:
        System.out.println("6. Obtindre un mapa on la clau siga el nom de ciutat i el valor la temperatura mínima més baixa d'eixa ciutat:");
        final Map<String,Double> ciutatTemBaja = CiutatDAO.getAll()
                .stream()
                .collect(Collectors.toMap(Ciutat::getNom, 
                        t -> Collections.min(t.getTemperaturesMinimes())
                        ));
        ciutatTemBaja.forEach((c,t) -> System.out.println("Ciudad: " + c + " - Temperatura mínima: " + t));
        // 7. Obtindre un mapa on les claus són les províncies i els valors són una llista de les ciutats d'aquella província:
        System.out.println("7. Obtindre un mapa on les claus són les províncies i els valors són una llista de les ciutats d'aquella província:");
        final Map<String,List<Ciutat>> provCiudad = CiutatDAO.getAll()
                .stream()
                .collect(Collectors.groupingBy(Ciutat::getProvincia));
        
                provCiudad.forEach((p,c) -> System.out.println(p + ": " + c));
                System.out.println("----------------------------------------------"); 
        // 8. Obtindre en un mapa la quantitat de ciutats per cada província:
        System.out.println("8. Obtindre en un mapa la quantitat de ciutats per cada província:");
        final Map<String,Long> provNumCiu = CiutatDAO.getAll()
                .stream()
                .collect(Collectors.groupingBy(
                        Ciutat::getProvincia,
                       //Para ordenar //TreeMap::new,
                        Collectors.counting()
                ));
        provNumCiu.forEach((p,n) -> System.out.println(p + ": " + n));
        System.out.println("----------------------------------------------"); 
        // 9. Obtindre un mapa on les claus són les províncies i els valors són una llista del nom de les ciutats d'aquella província:
        System.out.println("9. Obtindre un mapa on les claus són les províncies i els valors són una llista del nom de les ciutats d'aquella província:");
        final Map<String,List<String>> provNomCiu = CiutatDAO.getAll()
                .stream()
                .collect(Collectors.groupingBy(Ciutat::getProvincia,
                        Collectors.mapping(Ciutat::getNom, toList())));
        provNomCiu.forEach((p,c) -> System.out.println(p + ": " + c));
        System.out.println("----------------------------------------------"); 
        // 10. Obtindre un mapa amb la província com a clau i com a valor la mitjana de les temperatures més altes de les ciutats d'aquella província:
        System.out.println("10. Obtindre un mapa amb la província com a clau i com a valor la mitjana de les temperatures més altes de les ciutats d'aquella província:");
        final Map<String,Double> proMediaTemAlt = CiutatDAO.getAll()
                .stream()
                .collect(Collectors.groupingBy(Ciutat::getProvincia,
                Collectors.averagingDouble(c -> c.getTemperaturesMaximes().stream().mapToDouble(x -> x).max().orElse(0)
                )));
        proMediaTemAlt.forEach((c,t) -> System.out.println(c + ": " + t));
        System.out.println("----------------------------------------------"); 
        // 11. Obtindre un mapa amb la província com a clau i la quantitat de ciutats (Integer) amb totes les temperatures mitjanes superiors a 16.5 graus en aquella província:

    }
    
}
