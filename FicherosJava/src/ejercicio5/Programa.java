/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio5;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Programa {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int opcion = 0;
        do {
            try {
                menu();
                opcion = teclat.nextInt();
                teclat.nextLine();
                executarOpcio(opcion);
            } catch (InputMismatchException e) {
                System.out.println("ERROR. Tipus de dada incorrecta.");
                teclat.nextLine();
            }
        } while (opcion != 5);
        
        
    }
    
    public static void menu() {
        System.out.println();
        System.out.println("---------TEMPERATURAS---------");
        System.out.println("1. MOSTRAR CIUDAD");
        System.out.println("2. MÁXIMA TEMPERATURA");
        System.out.println("3. MÍNIMA TEMPERATURA");
        System.out.println("4. MÁXIMA PRECIPITACIÓN");
        System.out.println("5. SALIR");
        System.out.print("Introduce una opción [1-5]: ");
    }
    
    private static void executarOpcio(int opcio) {
        
        Map<Ciutat, DadesMeteorologiques> mapaDatosMeteorologicos = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\frane\\Documents\\NetBeansProjects\\FicherosJava\\src\\ejercicio5\\Aemet20171031.csv"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                String nombreCiudad = datos[0];
                String provincia = datos[1];
                double temperaturaMaxima = Double.parseDouble(datos[2]);
                String horaMaxima = datos[3];
                double temperaturaMinima = Double.parseDouble(datos[4]);
                String horaMinima = datos[5];
                double precipitaciones = Double.parseDouble(datos[6]);
                Ciutat ciudad = new Ciutat(nombreCiudad, provincia);
                DadesMeteorologiques datosMeteorologicos = new DadesMeteorologiques(temperaturaMaxima, horaMaxima,
                        temperaturaMinima, horaMinima, precipitaciones);
                mapaDatosMeteorologicos.put(ciudad, datosMeteorologicos);
            }
            }   catch (IOException ex) {
                System.out.println("ERROR!!");
        }
        
        switch (opcio) {
            case 1 -> mostrarCiudad(mapaDatosMeteorologicos);
            case 2 -> maximaTemperatura(mapaDatosMeteorologicos);
            case 3 -> minimaTemperatura(mapaDatosMeteorologicos);
            case 4 -> maximaPrecipitacion(mapaDatosMeteorologicos);
        }
    }
    
    public static void mostrarCiudad(Map<Ciutat, DadesMeteorologiques> mapaDatosMeteorologicos){
        for (Map.Entry<Ciutat, DadesMeteorologiques> entry : mapaDatosMeteorologicos.entrySet()) {
            System.out.println("-----------------------------------------------------");
            System.out.println("Ciudad: " + entry.getKey());
            System.out.println("Datos meteorológicos: " + entry.getValue());
        }
    }
    
    public static void maximaTemperatura(Map<Ciutat, DadesMeteorologiques> mapaDatosMeteorologicos){
        double maxima = Double.MIN_VALUE;
        Ciutat ciudadMaximaTemperatura = null;
        
        for(Map.Entry<Ciutat, DadesMeteorologiques> entry : mapaDatosMeteorologicos.entrySet()){
            maxima = entry.getValue().getTemperaturaMaxima();
            ciudadMaximaTemperatura = entry.getKey();
        }
        
        System.out.println("------------------------------------------");
        System.out.println("Ciudad con máxima temperatura: " + ciudadMaximaTemperatura);
        System.out.println("Temperatura máxima: " + maxima + "ºC");
    }
    
    public static void minimaTemperatura(Map<Ciutat, DadesMeteorologiques> mapaDatosMeteorologicos){
        double minima = Double.MAX_VALUE;
        Ciutat ciudadMinimaTemperatura = null;
        
        for(Map.Entry<Ciutat, DadesMeteorologiques> entry : mapaDatosMeteorologicos.entrySet()){
            minima = entry.getValue().getTemperaturaMinima();
            ciudadMinimaTemperatura = entry.getKey();
        }
        
        System.out.println("------------------------------------------");
        System.out.println("Ciudad con mínima temperatura: " + ciudadMinimaTemperatura);
        System.out.println("Temperatura mínima: " + minima + "ºC");
    }
    
    public static void maximaPrecipitacion(Map<Ciutat, DadesMeteorologiques> mapaDatosMeteorologicos){
        double maxima = Double.MIN_VALUE;
        Ciutat ciudadMaximaPrecipitacion = null;
        
        for(Map.Entry<Ciutat, DadesMeteorologiques> entry : mapaDatosMeteorologicos.entrySet()){
            maxima = entry.getValue().getPrecipitacions();
            ciudadMaximaPrecipitacion = entry.getKey();
        }
        
        System.out.println("------------------------------------------");
        System.out.println("Ciudad con máxima precipitación: " + ciudadMaximaPrecipitacion);
        System.out.println("Precipitación máxima " + maxima);
    }
}
