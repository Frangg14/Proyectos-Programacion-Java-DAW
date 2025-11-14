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
public class Practica1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        File f = new File("C:\\Users\\frane\\Desktop\\DAW\\Programación (Nuevo)\\U13\\usuario");
        System.out.println(f.getAbsolutePath());
        System.out.println(f.getName());
        File f1 = new File("C:\\Users\\frane\\Desktop\\DAW\\Programación (Nuevo)\\U13\\usuario\\prueba.txt");
        System.out.println(f1.getAbsolutePath());
        System.out.println(f1.getName());
        File f2 = new File("Usuario\\temp");
        System.out.println(f2.getParent());
        File f3 = new File("temp\\prueba.txt");
        System.out.println(f3.getParent());
        
    }
    
}
