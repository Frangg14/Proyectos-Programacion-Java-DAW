package solucio.recursivitat;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Recursivitat {

    public static void main(String[] args) {
        var llista1 = List.of(25, 12, 5, 4, 22, 48);
        System.out.println(trobarMinim(llista1));
/*
        System.out.println(invertirCadena("Hola Mundo"));

        System.out.println(calcularPotencia(2, 3));

        var llista2 = new LinkedList<Integer>(llista1);
        invertirLlista(llista2);
        System.out.println(llista2);

        System.out.println(esPalindroma("hola"));
        System.out.println(esPalindroma("olo"));
        System.out.println(esPalindroma("arra"));
        System.out.println(esPalindroma("asisa"));
        System.out.println(esPalindroma("aseasa"));*/

    }

    // 1. Crea una funció recursiva per trobar el mínim valor en una llista d'enters:
    public static int trobarMinim(List<Integer> llista) {
        if (llista.size() == 1) {
            return llista.get(0);
        } else {
            int primer = llista.get(0);
            List<Integer> resta = llista.subList(1, llista.size());
            return Math.min(primer, trobarMinim(resta));
        }
    }

    // 2. Escriu una funció recursiva per invertir una cadena de text:
    public static String invertirCadena(String cadena) {
        if (cadena.isEmpty()) {
            return cadena;
        } else {
            char primerCaracter = cadena.charAt(0);
            String restaCadena = cadena.substring(1);
            return invertirCadena(restaCadena) + primerCaracter;
        }
    }

    // 2BIS. TAIL RECURSION
    public static String invertirCadena2(String cadena) {
        return invertirCadenaHelper(cadena, "");
    }

    private static String invertirCadenaHelper(String cadena, String invertida) {
        if (cadena.isEmpty()) {
            return invertida;
        } else {
            char primerCaracter = cadena.charAt(0);
            String restaCadena = cadena.substring(1);
            return invertirCadenaHelper(restaCadena, primerCaracter + invertida);
        }
    }

    // 3. Crea una funció recursiva per comptar el nombre de dígits d'un enter:
    public static int calcularPotencia(int base, int exponent) {
        if (exponent == 0) {
            return 1;
        } else {
            return base * calcularPotencia(base, exponent - 1);
        }
    }

    // 4. Implementa una funció recursiva per invertir una llista enllaçada:
    public static void invertirLlista(LinkedList<Integer> llista) {
        if (llista.size() > 1) {
            int primerElement = llista.removeFirst();
            invertirLlista(llista);
            llista.addLast(primerElement);
        }
    }

    // 4BIS. TAIL RECURSION
    public static void invertirLlista2(LinkedList<Integer> llista) {
        invertirLlistaHelper(llista, new LinkedList<>());
    }

    private static void invertirLlistaHelper(LinkedList<Integer> original, LinkedList<Integer> invertida) {
        if (original.isEmpty()) {
            original.addAll(invertida);
        } else {
            invertida.addFirst(original.removeFirst());
            invertirLlistaHelper(original, invertida);
        }
    }

    // 5. Escriu una funció recursiva per determinar si una paraula és un palíndrom:
    public static boolean esPalindroma(String frase) {
        if (frase.length() <= 1) {
            return true;
        }
        if (frase.charAt(0) != frase.charAt(frase.length() - 1)) {
            return false;
        } else {
            String subcadena = frase.substring(1, frase.length() - 1);
            return esPalindroma(subcadena);
        }
    }

}
