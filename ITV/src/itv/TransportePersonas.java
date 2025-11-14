/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public class TransportePersonas extends Vehicle{
    private int plazas;
    
    public TransportePersonas(String matricula, String model, TipusVehicle tipusVehicle, double cilindrada, int cc, int plazas) {
        super(matricula, model, tipusVehicle, cilindrada, cc);
        this.plazas = plazas;
    }
    
    public int getPlazas() {
        return this.plazas;
    }

    @Override
    public double calcularPrecio() {
        return super.calcularPrecio();
    }
}
