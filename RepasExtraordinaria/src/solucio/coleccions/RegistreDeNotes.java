package solucio.coleccions;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class RegistreDeNotes {

    private TreeMap<String, ArrayList<Integer>> registre;

    public RegistreDeNotes() {
        registre = new TreeMap<>();
    }

    public void afegirQualificacio(String estudiant, int qualificacio) {
        if (registre.containsKey(estudiant)) {
            registre.get(estudiant).add(qualificacio);
        } else {
            registre.put(estudiant, new ArrayList<>(List.of(qualificacio)));
        }
    }

    public double mitjanaQualificacionsEstudiant(String estudiant) {
        List<Integer> qualificacions = registre.get(estudiant);
        if (qualificacions == null || qualificacions.isEmpty()) {
            return 0.0;
        }

        int suma = 0;
        for (int qualificacio : qualificacions) {
            suma += qualificacio;
        }

        return (double) suma / qualificacions.size();
    }

    public double mitjanaGeneral() {
        if (registre.isEmpty()) {
            return 0.0;
        }

        int totalQualificacions = 0;
        int quantitatQualificacions = 0;

        for (List<Integer> qualificacions : registre.values()) {
            for (int qualificacio : qualificacions) {
                totalQualificacions += qualificacio;
            }
            quantitatQualificacions += qualificacions.size();
        }

        return (double) totalQualificacions / quantitatQualificacions;
    }
}
