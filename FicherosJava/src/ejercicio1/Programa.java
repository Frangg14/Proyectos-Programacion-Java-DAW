/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Programa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {    
        String rutaDirectorio = "C:\\Users\\frane\\Documents\\pruebas\\";
        //Crear las 10 carpetas del 0 al 9
        for (int i = 0; i < 10; i++) {
            String nombreCarpeta = String.valueOf(i);
            String rutaCompleta = rutaDirectorio + nombreCarpeta;
            File directorio = new File(rutaCompleta);
            if (directorio.mkdir()) {
                System.out.println("Carpeta '" + nombreCarpeta + "' creada correctamente.");
            } else {
                System.out.println("No se ha podido crear.");
            }
            //Crear 100 archivos txt con un número aleatorio
            for (int j = 1; j <= 100; j++) {
                Random r = new Random();
                int numeroAleatorio = r.nextInt(1001);
                String nombreArchivo = "archivo " + numeroAleatorio + ".txt";
                File archivo = new File(directorio, nombreArchivo);
                try{
                    archivo.createNewFile();
                } catch(IOException e){
                    System.out.println("ERROR!!");
                }
                //Escribir en el txt una cadena de números del 0 al 99
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))){
                    for (int k = 0; k < 100; k++) {
                        bw.write(String.valueOf(k));
                        bw.newLine();
                    }
                } catch(IOException e){
                    System.out.println("ERROR!!");
                }
                
            }
        }
    }
    
}
