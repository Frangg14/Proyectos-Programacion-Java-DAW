/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5;

import java.io.Serializable;

public class DadesMeteorologiques implements Serializable{
   private double temperaturaMaxima;
   private String horaMaxima;
   private double temperaturaMinima;
   private String horaMinima;
   private double precipitacions;

    public DadesMeteorologiques(double temperaturaMaxima, String horaMaxima, double temperaturaMinima, String horaMinima, double precipitacions) {
        this.temperaturaMaxima = temperaturaMaxima;
        this.horaMaxima = horaMaxima;
        this.temperaturaMinima = temperaturaMinima;
        this.horaMinima = horaMinima;
        this.precipitacions = precipitacions;
    }

    public double getTemperaturaMaxima() {
        return temperaturaMaxima;
    }

    public void setTemperaturaMaxima(double temperaturaMaxima) {
        this.temperaturaMaxima = temperaturaMaxima;
    }

    public String getHoraMaxima() {
        return horaMaxima;
    }

    public void setHoraMaxima(String horaMaxima) {
        this.horaMaxima = horaMaxima;
    }

    public double getTemperaturaMinima() {
        return temperaturaMinima;
    }

    public void setTemperaturaMinima(double temperaturaMinima) {
        this.temperaturaMinima = temperaturaMinima;
    }

    public String getHoraMinima() {
        return horaMinima;
    }

    public void setHoraMinima(String horaMinima) {
        this.horaMinima = horaMinima;
    }

    public double getPrecipitacions() {
        return precipitacions;
    }

    public void setPrecipitacions(double precipitacions) {
        this.precipitacions = precipitacions;
    }
   
   
}
