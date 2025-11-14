/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import dao.ProducteDAO;
import dto.Producte;
import java.security.CodeSigner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.TreeMap;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;

/**
 *
 * @author jrmd
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Guarda en un ArrayList els productes que costen entre 100 i 300 euros (sense iva)
        ArrayList<Producte> prod100Y300 = ProducteDAO.getAll()
                .stream()
                .filter(p -> p.getPreu() >= 100 && p.getPreu() <= 300)
                .collect(Collectors.toCollection(ArrayList::new));
        System.out.println(prod100Y300);
        System.out.println("--------------------------------------------");
        // 2. Guarda en un LinkedHashSet els preus dels productes d'alimentació, ordenats de major a menor
        LinkedHashSet<Double> prodAlimentacion = ProducteDAO.getAll()
                .stream()
                .filter(c -> c.getCategoria().contains("Aliments"))
                .map(Producte::getPreu)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(prodAlimentacion);
        System.out.println("--------------------------------------------");
        // 3. Guarda en un List aquells productes que el seu nom comence per "A" sabent que la llista ha de quedar immutable.
        List<String> productesA = ProducteDAO.getAll()
                .stream()
                .filter(n -> n.getNom().startsWith("A"))
                .map(Producte::getNom)
                .collect(Collectors.toUnmodifiableList());
        System.out.println(productesA);
        System.out.println("--------------------------------------------");
        // 4. Guarda en un String les categories (sense repetir), ordenades alfabèticament i separades per comes.
        String categorias = ProducteDAO.getAll()
                .stream()
                .map(Producte::getCategoria)
                .sorted()
                .collect(joining(", "));
        System.out.println(categorias);
        System.out.println("--------------------------------------------");
        // 5. Guarda el producte amb el preu més alt
        Producte productoCaro = ProducteDAO.getAll()
                .stream()
                .collect(Collectors.maxBy(Comparator.comparingDouble(Producte::getPreu)))
                .orElse(null);
        System.out.println(productoCaro);
        System.out.println("--------------------------------------------");
        // 6. Guarda el producte amb el nom més curt
        Producte productoNomCorto = ProducteDAO.getAll()
                .stream()
                .collect(Collectors.minBy(Comparator.comparingInt(p -> p.getNom().length())))
                .orElse(null);
        System.out.println(productoNomCorto);
        System.out.println("--------------------------------------------");
        // 7. Guarda la mitjana de preus dels procesadors
        /*OptionalDouble mediaPreciosProcesador = ProducteDAO.getAll()
                .stream()
                .filter(p -> p.getCategoria().contains("Procesadors"))
                .mapToDouble(Producte::getPreu)
                .average();
        double valor = mediaPreciosProcesador.getAsDouble();*/
        
        double mitjanaProcesadors = ProducteDAO.getAll().stream()
                .filter(p -> p.getCategoria().equals("Procesadors"))
                .collect(Collectors.averagingDouble(Producte::getPreu));
        System.out.println(mitjanaProcesadors);
        //System.out.printf("%.2f\n", valor);
        System.out.println("--------------------------------------------");
        // 8. Guarda en un mapa agrupant per categoria la llista de productes de cada categoria
        Map<String,List<String>> mapListaProductosCat = ProducteDAO.getAll()
                .stream()
                .collect(Collectors.groupingBy(Producte::getCategoria, mapping(Producte::getNom, toList())));
        System.out.println(mapListaProductosCat);
        System.out.println("--------------------------------------------");
        // 9. Guarda en un mapa agrupant per categoria la mitjana de preus de cada categoria
        Map<String,Double> mediaCategoria = ProducteDAO.getAll()
                .stream()
                .collect(Collectors.groupingBy(Producte::getCategoria, Collectors.averagingDouble(Producte::getPreu)));
        //System.out.println(mediaCategoria);
        //Más ordenado
        mediaCategoria.forEach((categoria, mitjana) -> System.out.println(categoria + ": " + mitjana));
        System.out.println("--------------------------------------------");
        // ¿Qué farà el següent codi?
        System.out.println("¿Que hara el siguiente codigo?");
        Map<Double, List<Producte>> tramsDe100 = ProducteDAO.getAll().stream()
                .collect(Collectors.groupingBy(p -> Math.round(p.getPreu() / 100) * 100.0));
        tramsDe100.forEach((preu, llista) -> System.out.println(preu + ": " + llista));
        System.out.println(tramsDe100);
        System.out.println("--------------------------------------------");
        // 9. Guarda en un mapa agrupant per la primera lletra del nom del producte, la llista de noms per a cada grup
        Map<Character, List<String>> nomsPerPrimeraLletra = ProducteDAO.getAll().stream()
                .map(Producte::getNom)
                .collect(Collectors.groupingBy(n -> n.charAt(0)));
        nomsPerPrimeraLletra.forEach((lletra, noms) -> System.out.println(lletra + ": " + noms));
        System.out.println("--------------------------------------------");
        // 10. Guarda la mateixa informació d'abans però ara en un LinkedHashMap ordenat per clau
        LinkedHashMap<Character, List<String>> nomPorPrimeraLetraLHM = ProducteDAO.getAll()
                .stream()
                .map(Producte::getNom)
                .collect(Collectors.groupingBy(n -> n.charAt(0), LinkedHashMap::new, Collectors.toList()));
        nomPorPrimeraLetraLHM.forEach((letra, nombres) -> System.out.println(letra + ": " + nombres));
        System.out.println("--------------------------------------------");
        // 11. Guarda un mapa amb dos grups (true i false). El primer agruparà els productes d'Aliments, i el segon agruparà la resta.
        Map<Boolean,List<Producte>> gruposAlimentos = ProducteDAO.getAll()
                .stream()
                .collect(Collectors.partitioningBy(p -> p.getCategoria().contains("Aliments")));
        gruposAlimentos.forEach((booleano, lista) -> System.out.println(booleano + ": " + lista));
        System.out.println("--------------------------------------------");
        // 12. Guarda un mapa amb dos grups (true i false). El primer agruparà els noms dels productes que comencen per vocal separats per commes, i el segon la resta.
        Map<Boolean, String> productosEmpiezaVocal = ProducteDAO.getAll()
                .stream()
                .map(Producte::getNom)
                .collect(Collectors.partitioningBy(ProducteDAO::comensaPerVocal, Collectors.joining(", ")));
        productosEmpiezaVocal.forEach((booleano, lista) -> System.out.println(booleano + ": " + lista));
        System.out.println("--------------------------------------------");
        // 13. Guarda en un mapa agrupant per categoria el noms dels productes separats per comes per a cada categoria
        Map<String, String> productosCategoria = ProducteDAO.getAll()
                .stream()
                .collect(Collectors.groupingBy(Producte::getCategoria, Collectors.mapping(Producte::getNom, Collectors.joining(", "))));
        productosCategoria.forEach((categoria, nombre) -> System.out.println(categoria + ": " + nombre));
        System.out.println("--------------------------------------------");
        // 14. Guarda en un mapa agrupant per categoria un LinkedHashSet dels preus d'eixa categoria

        // 15. Mostra el mateix mapa d'abans pero ara guarda els preus en un LinkedList ordenat de menor a major.

        // 16. Guarda en un mapa agrupant per categoria la quantitat de productes d'eixa categoria

        // 17. Guarda la mateixa informació d'abans però ara en un TreeMap<String,Integer>
     
        //18. Guarda en un Array d'Strings aquelles categories (sense repetir i ordenades) que tinguen algun producte més car dels 100 euros

    }

}
