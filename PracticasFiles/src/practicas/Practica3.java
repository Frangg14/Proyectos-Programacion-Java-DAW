/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicas;

import java.io.File;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

public class Practica3 {
    
    public static File propiedadesFicheros(String fichero){
         File f = new File(fichero);
         System.out.println(f.length());
         Date data = new Date(f.lastModified());
         LocalDateTime fechaNueva = LocalDateTime.ofInstant(data.toInstant(), ZoneId.systemDefault());
         System.out.println(fechaNueva);
         return f;
    }
    
    public static void main(String[] args) {
        propiedadesFicheros("C:\\Users\\frane\\Desktop\\DAW\\Programación (Nuevo)\\U13\\alumnes_notes.txt");
    }
    
}
