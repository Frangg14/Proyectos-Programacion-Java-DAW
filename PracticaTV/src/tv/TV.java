/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tv;

/**
 *
 * @author frane
 */
public class TV {
    private int canal;
    private int volumen;
    private boolean encendido;

    public TV(int canal, int volumen, boolean encendido) {
        this.canal = canal;
        this.volumen = volumen;
        this.encendido = encendido;
    }

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        this.canal = canal;
    }

    public int getVolumen() {
        return volumen;
    }

    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }
    
    public void encender(){
        this.encendido = true;
    }
    public void apagar(){
        this.encendido = false;
    }
    public void bajarVolumen(){
        if(volumen != 0){
            this.volumen--;
        }
    }
    public void subirVolumen(){
        if(volumen != 100 || volumen >= 0){
            this.volumen++;
        }
    }
    public void bajarCanal(){
        if(canal == 1){
            this.canal = 50;
        } else {
            this.canal--;
        }
    }
    public void subirCanal(){
        if(canal == 50){
            this.canal = 1;
        } else {
            this.canal++;
        }
    }
}
