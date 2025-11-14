package solucio.poo2;

import poo.*;
import java.util.List;

public class Test {

    public static void main(String[] args) {
        /*
        Suposem que estàs desenvolupant un joc de simulació de vida marina. En aquest joc, tens diferents tipus de criatures marines, com a peixos i cetacis, i vols representar-les .
        mitjançant una jerarquia de classes.

        - Crea una classe CriaturaMarina que continga els atributs nom i edat, amb els mètodes toString, nadar, alimentar i getTipus. 
        Estos tres últims no es poden implementar i ho faràn les classes derivades.
        - Crea la classe concreta Peix que és una CriaturaMarina. Afegirà l'atribut "color" als de CriaturaMarina i el mètode "amagar"
        - Crea la classe concreta Cetaci que és una CriaturaMarina. Afegirà l'atribut "longitud" als de la CriaturaMarina i el mètode "respirar"
        - Crea les classes concretes Dofí i Catxalot, que són Cetacis, amb els atributs "especie" i "pes" respectivament.

        A banda de la sobrescriptura per als mètodes que ho demanen, has de sobrescriure el mètode toString per a que mostre el tipus d'animal, dos punts, 
        i tots els atributs heredats i concrets.

        Finalment es demana en el programa principal (main) crear una llista de criatures marines que continga distintes criatures marines, 
        i comprovar que es pot recorrer la llista invocant per a cada element al mètode "nadar" sense cap problema i també imprimint cada element. ¿Cóm podem fer per a invocar al mètode "respirar"?
        
        
        AMPLIACIÓ: Més endavant volem crear les subclasses de peixos "Daurada" i "Salpa" i ens adonem que no tots els peixos s'amaguen (la Daurada no s'amaga i la Salpa sí). Això trenca el Principi de Substitució de Liskov. 
        Investigant trobem que la solució es troba en les interfícies. Modifica la classe "Peix" eliminant el mètode "amagar". Crea la interfície "Amagable" i les classes "Daurada" i "Salpa". 
        Crea també la classe Tortuga que és una CriaturaMarina amagable. Finalment prova en el Test a crear un ArrayList d'Amagables i comprova que funciona le mètode amagar en tots els elements.
         */
        
        final List<CriaturaMarina> animals = List.of(
                new Dofi("Dofí geperut atlàntic", 3, "Ferdinand", 4),
                new Peix("verd", "Dory", 7),
                new Catxalot(15, 12, "Willy", 10),
                new Cetaci(20, "Pluto", 8)
        );
        
        for (CriaturaMarina animal : animals) {
            System.out.println(animal);
            animal.nadar();
            if(animal instanceof Cetaci cetaci) cetaci.respirar();
        }
        System.out.println("-----------------------------------------------");
        final List<Amagable> amagables = List.of(
                new Tortuga("Leonardo", 21),
                new Salpa("groc", "Flounder", 5),
                new Tortuga("Michelangelo", 21)
        );
        
        for (Amagable amagable : amagables) {
            if(amagable instanceof CriaturaMarina criatura) System.out.print(criatura.getTipus() + " - ");
            amagable.amagarse();
            
        }
        
        
        
        
    }

}
