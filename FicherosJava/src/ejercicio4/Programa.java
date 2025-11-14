/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Programa {

    public static void main(String[] args) {
        String ruta = "C:\\Users\\frane\\Documents\\NetBeansProjects\\FicherosJava\\src\\ejercicio4\\alumnes_notes.txt";

        // Mapa para almacenar el nombre del alumno y su nota media
        Map<String, Integer> mapaNotasMedias = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Dividir la línea en tokens
                String[] tokens = linea.split(" ");
                String nombreAlumno = tokens[0] + " " + tokens[1]; // Nombre del alumno
                int sumaNotas = 0;
                // Calcular la suma de las notas
                for (int i = 2; i < tokens.length; i++) {
                    sumaNotas += Integer.parseInt(tokens[i]);
                }
                // Calcular la nota media
                int notaMedia = sumaNotas / (tokens.length - 2);
                // Almacenar el nombre del alumno y su nota media en el mapa
                mapaNotasMedias.put(nombreAlumno, notaMedia);
            }
        } catch (IOException e) {
            System.out.println("ERROR!!");
        }

        // Mostrar por pantalla el nombre de cada alumno y su nota media
        for (Map.Entry<String, Integer> entry : mapaNotasMedias.entrySet()) {
            System.out.println(entry.getKey() + " (" + entry.getValue() + ")");
        }
    }
}
