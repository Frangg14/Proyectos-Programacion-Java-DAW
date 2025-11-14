/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coleccions;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/**
 *
 * @author frane
 */
public class RegistreDeNotes {
    private TreeMap<String, ArrayList<Integer>> notes;

    public RegistreDeNotes() {
        notes = new TreeMap<>();
    }
    
    public void afegirQualificacio(String estudiant, int qualificacio){
        if (notes.containsKey(estudiant)){
            notes.get(estudiant).add(qualificacio);
        } else {
            notes.put(estudiant, new ArrayList<>(List.of(qualificacio)));
        }
    }
    
    public double mitjanaQualificacionsEstudiant(String estudiant){
        if(notes.containsKey(estudiant)){
            ArrayList<Integer> qualificacions = notes.get(estudiant);
            int suma = 0;
            for (Integer qualificacio : qualificacions) {
                suma += qualificacio;
            }
            return (double) suma / qualificacions.size();
        } else {
            return 0.0;
        }
    }
    
    public double mitjanaQualificacionsGeneral(){
        int totalQualificacions = 0;
        int sumaTotal = 0;
        for (ArrayList<Integer> qualificacions : notes.values()) {
            for (Integer qualificacio : qualificacions) {
                sumaTotal += qualificacio;
                totalQualificacions++;
            }
        }
        return (double) sumaTotal / totalQualificacions;
    }
}
