/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

import itv.util.GestorIO;

public class ListaVehiculos {
    protected Vehicle[] vehicles;

    public ListaVehiculos(Vehicle[] vehicles) {
        this.vehicles = vehicles;
    }
    
    public void anyadir(Vehicle vehiculo){
        for (int i = 0; i < this.vehicles.length - 1; i++) {
            do{
               vehiculo = vehicles[i]; 
            }
            while(this.vehicles[i] == null);
        }
    }
    
    public boolean estaVacia(){
        return this.vehicles.length == 0;
    }

    public Vehicle[] getVehicles() {
        return vehicles;
    }
    
    public void mostrarPrecio(){
        GestorIO cs = new GestorIO();
        for (int i = 0; i < this.vehicles.length - 1; i++) {
            Vehicle vehiculo = vehicles[i];
            cs.out("El vehiculo " + vehicles[i] + "tiene de precio " + vehiculo.calcularPrecio());
        }
    }
}
