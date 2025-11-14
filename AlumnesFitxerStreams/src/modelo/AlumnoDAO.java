
package modelo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import static java.util.stream.Collectors.toList;

public class AlumnoDAO {
    public static List<Alumno> getAll(){
        return readAlumnos().stream()
                .map(AlumnoDAO::lineToAlumno)
                .collect(toList());
    }
    
    public static boolean persistAll(List<Alumno> alumnos){
        try {
            Files.write(Paths.get("src/modelo/alumnos.txt"),
                    alumnosToString(alumnos),
                    StandardCharsets.UTF_8);
            return true;
        } catch (IOException ex) {
            return false;
        }
    }
    
    private static List<String> readAlumnos(){
        try {
            return Files.readAllLines(Paths.get("src/modelo/alumnos.txt"));
        } catch (IOException ex) {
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
        return alumnos.stream()
                .map(AlumnoDAO::alumnoToLine)
                .toList();
    }
}
