package recursivitat;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Recursivitat {

    public static void main(String[] args) {
         
        var llista1 = List.of(25, 12, 5, 4, 22, 48);
        System.out.println(trobarMinim(llista1));

        System.out.println(invertirCadena("Hola Mundo"));
        
        System.out.println(calcularPotencia(2, 3));

        var llista2 = new LinkedList<Integer>(llista1);
        System.out.println(llista2);
        invertirLlista(llista2);
        System.out.println(llista2);

        System.out.println(esPalindroma("hola"));
        System.out.println(esPalindroma("olo"));
        System.out.println(esPalindroma("arra"));
        System.out.println(esPalindroma("asisa"));
        System.out.println(esPalindroma("aseasa"));
        
    }

    // 1. Crea una funció recursiva per trobar el mínim valor en una llista d'enters:
    public static int trobarMinim(List<Integer> lista){
        if(lista.size() == 1){
            return lista.get(0);
        }
        
        int primerElemento = lista.get(0);
        List<Integer> sublista = lista.subList(1, lista.size());
        int minimoRestante = trobarMinim(sublista);
        
        if(primerElemento < minimoRestante){
            return primerElemento;
        } else {
            return minimoRestante;
        }
    }
    // 2. Escriu una funció recursiva per invertir una cadena de text:
    public static String invertirCadena(String cadena){
        if (cadena == null || cadena.length() <= 1) {
            return cadena;
        }
        return invertirCadena(cadena.substring(1)) + cadena.charAt(0);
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
    // 5. Escriu una funció recursiva per determinar si una paraula és un palíndrom:
    public static boolean esPalindroma(String palabra){
        if (palabra.length() == 0 || palabra.length() == 1) {
            return true;
        }
        if(palabra.charAt(0) == palabra.charAt(palabra.length() - 1)){
            return esPalindroma(palabra.substring(1, palabra.length() - 1));
        } else {
            return false;
        }
    }
}
