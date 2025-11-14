/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public class Furgoneta extends TransporteCarga{
    
    public Furgoneta(String matricula, String model, TipusVehicle tipusVehicle, double cilindrada, int cc, double pma) {
        super(matricula, model, tipusVehicle, cilindrada, cc, pma);
    }

    @Override
    public double calcularPrecio() {
        return super.calcularPrecio(); 
    }
}
