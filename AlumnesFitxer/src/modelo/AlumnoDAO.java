
package modelo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AlumnoDAO {
    public static List<Alumno> getAll(){
        List<Alumno> alumnos = new ArrayList<>();
        List<String> lineas = readAlumnos();
        for(String linea: lineas){
            alumnos.add(lineToAlumno(linea));
        }
        return alumnos;
    }
    
    public static boolean persistAll(List<Alumno> alumnos){
        try {
            List<String> filas = alumnosToString(alumnos);
            Path p = Paths.get("src/modelo/alumnos.txt");
            Files.write(p, filas, StandardCharsets.UTF_8);
            return true;
        } catch (IOException ex) {
            System.out.println(ex);
            return false;
        }
    }
    
    private static List<String> readAlumnos(){
        try {
            Path p = Paths.get("src/modelo/alumnos.txt");
            return Files.readAllLines(p);
        } catch (IOException ex) {
            System.out.println("Error entrada/salida");
            return new ArrayList<>();
        }
    }
    
    private static Alumno lineToAlumno(String linea){
        final String[] partes = linea.split(": ");
        final String[] notas = partes[1].split(" ");
        return new Alumno(
                partes[0], 
                Double.parseDouble(notas[0]), 
                Double.parseDouble(notas[1]), 
                Double.parseDouble(notas[2])
        );
    }
    
    private static String alumnoToLine(Alumno a){
        return a.nombre() + ": " + a.notaT1() + " " + a.notaT2() + " " + a.notaT3();
    }
    
    private static List<String> alumnosToString(List<Alumno> alumnos){
        List<String> filas = new ArrayList<>();
        for(Alumno a: alumnos){
            filas.add(alumnoToLine(a));
        }
        return filas;
    }
}
