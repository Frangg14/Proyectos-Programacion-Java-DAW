/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica2;

/**
 *
 * @author frane
 */
public class Alumno extends Persona{
    private char nivel;
    
    public Alumno(char nivel, String dni, String nombre, int edad){
        super(dni,nombre,edad);
        this.nivel = validarNivel(nivel);
    }
    
    public Alumno(char nivel, Persona p){
        super(p);
        this.nivel = validarNivel(nivel);
    }
    
    public Alumno(Persona p){
        this('?', p);
    }
    
    public Alumno(String dni, String nombre, int edad){
        this('?',dni,nombre,edad);
    }
    
    public Alumno(Alumno a){
        this(a.nivel, a.dni, a.nombre, a.edad);
    }
    
    @Override
    public void visualizar(){
        super.visualizar();
        System.out.println("Nivel: " + this.nivel);
    }
    
    private static char validarNivel(char nivel){
        if(nivel == 'B' || nivel == 'M' || nivel == 'S'){
            return nivel;
        }else{
            return '?';
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Alumno{" + "nivel=" + nivel + '}';
    }
    
    
}
