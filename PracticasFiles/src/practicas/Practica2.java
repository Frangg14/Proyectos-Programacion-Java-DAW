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
public class Practica2 {

    public static void mostrarEstado(File f){
        System.out.println(f.exists());
        System.out.println(f.isFile());
        System.out.println(f.isDirectory());
    }
    
    public static void main(String[] args) {
        File f2 = new File("Usuario\\temp");
        File f3 = new File("temp\\prueba.txt");
        File f = new File("C:\\Users\\frane\\Desktop\\DAW\\Programación (Nuevo)\\U13\\usuario");
        File f1 = new File("C:\\Users\\frane\\Desktop\\DAW\\Programación (Nuevo)\\U13\\usuario\\prueba.txt");
        
        mostrarEstado(f);
        System.out.println("-------------");
        mostrarEstado(f1);
        System.out.println("-------------");
        mostrarEstado(f2);
        System.out.println("-------------");
        mostrarEstado(f3);
    }
    
}
