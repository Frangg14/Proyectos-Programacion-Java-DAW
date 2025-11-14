/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package alumnesfitxer;

import modelo.Alumno;
import modelo.AlumnoDAO;

public class AlumnesFitxer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        final var alumnos = AlumnoDAO.getAll();
        alumnos.forEach(System.out::println);
        System.out.println("-----------");
        alumnos.add(new Alumno("Felipe Martes", 9.2, 1.1, 2.1));
        alumnos.add(new Alumno("Marina Puerto Santos", 3.25, 7.5, 8.2));
        alumnos.forEach(System.out::println);
        System.out.println("-----------");
        //AlumnoDAO.persistAll(alumnos);
        final var alumnos2 = AlumnoDAO.getAll();
        alumnos2.forEach(System.out::println);

        
    }
    
}
