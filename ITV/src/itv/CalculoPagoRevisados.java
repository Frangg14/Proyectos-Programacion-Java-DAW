/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public class CalculoPagoRevisados extends Opcion{
    private Taller taller;
    private ListaVehiculos vehiculosFinalizados;

    public CalculoPagoRevisados(String titulo, Taller taller, ListaVehiculos vehiculosFinalizados) {
        super(titulo);
        this.taller = taller;
        this.vehiculosFinalizados = vehiculosFinalizados;
    }

    @Override
    public void ejecutar() {
        taller.mostrarBoxs();
        vehiculosFinalizados.mostrarPrecio();
    }
}
