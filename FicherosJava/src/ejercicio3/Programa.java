/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Programa {

    //Método para cargar todos los sinónimos
    public static TreeMap<String, List<String>> cargarSinonimos(String rutaArchivo){
        TreeMap<String, List<String>> sinonimos = new TreeMap<>();
        
        try (BufferedReader bw = new BufferedReader(new FileReader(rutaArchivo))){
            String linea;
            while((linea = bw.readLine()) != null){
                String[] partes = linea.split(",");
                if(partes.length >= 2){
                    String palabra = partes[0].trim().toLowerCase();
                    List<String> listaSinonimos = Arrays.asList(partes).subList(1, partes.length);
                    sinonimos.put(palabra, listaSinonimos);
                }
            }
        } catch (IOException ex) {
            System.out.println("ERROR!!");
        }
        return sinonimos;
    }
    
    
    public static void main(String[] args) {
        String ruta = "C:\\Users\\frane\\Documents\\NetBeansProjects\\FicherosJava\\src\\ejercicio3\\sinonimos.txt";
        
        TreeMap<String, List<String>> sinonimos = cargarSinonimos(ruta);
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una palabra en castellano: ");
        String palabra = sc.nextLine().trim().toLowerCase();

        // Buscar los sinónimos de la palabra ingresada por el usuario
        List<String> listaSinonimos = sinonimos.get(palabra);
        if (listaSinonimos != null) {
            System.out.println("Sinónimos de '" + palabra + "': " + listaSinonimos);
        } else {
            System.out.println("No se encontraron sinónimos para la palabra '" + palabra + "'.");
        }
    }
    
}
