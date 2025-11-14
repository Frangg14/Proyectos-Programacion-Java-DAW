/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentacorriente;

/**
 *
 * @author frane
 */
public class CuentaCorriente {
    private String dni;
    private String nombre;
    private double saldo;

    public CuentaCorriente(String dni, String nombre, double saldo) {
        this.dni = dni;
        this.nombre = nombre;
        this.saldo = saldo;
    }
    
    public CuentaCorriente(String dni, double saldo){
        this(dni,"Sin asignar",saldo);
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        if(dni.length() == 9){
            this.dni = dni;
        } 
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public double sacarDinero(double saldoSacado){
        if(this.saldo <= 0){
            System.out.println("No hay dinero para poder sacar.");
        } else {
            this.saldo = saldo - saldoSacado;
        }
        return this.saldo;
    }
    
    public double ingresarDinero(double dineroIngresado){
        return this.saldo + dineroIngresado;
    }
    
    public String mostrarInformacion() {
        return "CuentaCorriente{" + "dni=" + this.dni + ", nombre=" + this.nombre + ", saldo=" + this.saldo + '}';
    }
}
