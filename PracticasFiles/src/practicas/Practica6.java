/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicas;

import java.io.File;

/**
 *
 * @author frane
 */
public class Practica6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        File carpeta = new File("C:\\Users\\frane\\Desktop\\DAW\\Programación (Nuevo)\\U13");
        File[] arrayElements = carpeta.listFiles();
        
        for (File f : arrayElements) {
            if(f.isDirectory()){
                System.out.println("[DIR] ");
            } else {
                System.out.println("[FICH] ");
            }
            System.out.println(f.getName());
        }
    }
    
}
