/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public class ColaVehiculos extends ListaVehiculos{
    
    public ColaVehiculos(Vehicle[] vehicles) {
        super(vehicles);
    }
    
    public Vehicle sacar(){
        if(super.vehicles.length != 0){
            for (int i = 0; i < super.vehicles.length - 1; i++) {
            Vehicle vehicle = vehicles[i];
            super.vehicles[i] = null;
            return vehicle;
            }
        } else {
            return null;
        }
        return null;
    }
}
