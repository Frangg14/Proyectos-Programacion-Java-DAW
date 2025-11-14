/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Programa {

    public static boolean esPrimo(int numero){
        if(numero <= 1){
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if(numero % i == 0){
                return false;
            }   
        }
        return true;
    }
    
    public static void main(String[] args) {
        String ruta = "C:\\Users\\frane\\Documents\\NetBeansProjects\\FicherosJava\\src\\ejercicio2\\primos.txt";
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))){
            int cantidadPrimos = 10000; // Número de primos a encontrar
            int contadorPrimos = 0; // Contador de primos encontrados

            //Comenzar a buscar primos a partir del número 2
            int numeroActual = 2;
            while(contadorPrimos < cantidadPrimos){
                if(esPrimo(numeroActual)){
                    //Registrar tiempo de inicio (en ms)
                    long tiempoInicio = System.currentTimeMillis();
                    
                    bw.write(numeroActual + " " + tiempoInicio + " ms");
                    bw.newLine();
                    
                    contadorPrimos++;
                }
                //Pasar al siguiente número
                numeroActual++;
            }
        } catch (IOException ex) {
            System.out.println("ERROR!!");
        }
    }
}
