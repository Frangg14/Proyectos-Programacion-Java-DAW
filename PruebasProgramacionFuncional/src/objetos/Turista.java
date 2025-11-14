/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetos;

import java.util.List;

/**
 *
 * @author frane
 */
public class Turista extends Persona{
    private List<Viaje> viajes;

    public Turista(List<Viaje> viajes, String dni, String nombre, int edad) {
        super(dni, nombre, edad);
        this.viajes = viajes;
    }

    public List<Viaje> getViajes() {
        return viajes;
    }

    public void setViajes(List<Viaje> viajes) {
        this.viajes = viajes;
    }
    
    
}
