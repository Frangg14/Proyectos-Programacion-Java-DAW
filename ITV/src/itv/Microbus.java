/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public class Microbus extends TransportePersonas{
    
    public Microbus(String matricula, String model, TipusVehicle tipusVehicle, int cc, double cilindrada, int plazas) {
        super(matricula, model, tipusVehicle, cilindrada, cc, plazas);
    }

    @Override
    public double calcularPrecio() {
        if(super.getPlazas() > 0 && super.getPlazas() <= 20){
            if(super.getCc() >= 1200){
                return super.calcularPrecio() + (double) super.getPlazas() * 2 + 10;
            } else {
                return super.calcularPrecio() + (double) super.getPlazas() * 2;
            }
        } else {
            return 0;
        }
    }
}
