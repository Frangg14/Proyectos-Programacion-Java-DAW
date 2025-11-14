package principal;

import dao.*;
import dto.*;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

public class Principal {

    public static void main(String[] args) {
        
        // A) Mostra aquells professors que imparteixen més de dos assignatures (mostra l'objecte professor complet) [0.2p]
        System.out.println("A");
        ProfessorDAO.getAll()
                .stream()
                .filter(a -> a.getAssignatures().size() > 2)
                .forEach(System.out::println);
        System.out.println("------------------------------------------------------");
        
        // B) Mostra el nom de les assignatures impartides per tots els professors, sense duplicats i ordenades alfabèticament. [0.2p]
        System.out.println("B");
        System.out.println(ProfessorDAO.getAll()
                .stream()
                .filter(a -> !a.getAssignatures().isEmpty())
                .map(Professor::getAssignatures)
                .flatMap(a -> a.stream().map(Assignatura::getNom))
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "))
        );
        System.out.println("------------------------------------------------------");
        
        // C) Recol·lecta i mostra un mapa (Map) on s'associe per a cada nom de professor la quantitat d'assignatures que imparteix [0.4p]
        System.out.println("C");
        ProfessorDAO.getAll()
                .stream()
                .collect(Collectors.toMap(Professor::getNom, p -> p.getAssignatures().size()))
                .forEach((p,c) -> System.out.println("Profesor: " + p + " - Cantidad de asignaturas: " + c));
        System.out.println("------------------------------------------------------");
        
        // D) Recol·lecta i mostra un mapa (Map) on s'associe per a cada nom de professor la quantitat d'hores de classe que imparteix [0.4p]
        System.out.println("D");
                ProfessorDAO.getAll()
                        .stream()
                        .collect(Collectors.toMap(Professor::getNom, 
                                p -> p.getAssignatures().stream()
                                .mapToInt(Assignatura::getHoresSetmanals)
                                .sum()
                        ))
                        .forEach((p,h) -> System.out.println("Profesor: " + p + " - Horas: " + h));
        System.out.println("------------------------------------------------------");
        // E) Recol·lecta i mostra un mapa (Map) on s'associe per a cada DNI de professor el curs més alt on imparteix classe (si no te cap assignatura associada, el màxim curs serà 0) [0.5p]
        System.out.println("E");
            ProfessorDAO.getAll()
                    .stream()
                    .collect(Collectors.toMap(Professor::getDni, 
                            p -> p.getAssignatures().stream()
                            .mapToInt(Assignatura::getCurs)
                            .max()
                            .orElse(0)
                    ))
                    .forEach((dni,n) -> System.out.println("DNI Profesor: " + dni + " - " + n));
            System.out.println("------------------------------------------------------");

        // F) Recol·lecta i mostra un mapa (Map) on s'associe per a cada curs els noms d'assignatures d'eixe curs (separades per un guionet " - "). [0.6p]
        System.out.println("F");
            /*AssignaturaDAO.getAll()
                    .stream()
                    .collect(Collectors.toMap(Assignatura::getCurs, 
                            Collectors.mapping(Assignatura::getNom, Collectors.joining(", "))))
                    .forEach((curso,asig) -> System.out.println(curso + " - " + asig));*/
                System.out.println("------------------------------------------------------------");    
                

        // G) Recol·lecta i mostra un mapa (Map) on s'associe per a cada assignatura la llista de professors que la imparteixen [0.7p]
        System.out.println("G");
                    
    }

}
