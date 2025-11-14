/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ciclost
 */
public class Lloguer {
    private String nomClient;
    private String dniClient;
    private int diesOcupacio;
    private int posicioAmarrament;
    private Vaixell vaixell;

    public Lloguer(String nomClient, String dniClient, int diesOcupacio, int posicioAmarrament, Vaixell vaixell) {
        this.nomClient = nomClient;
        this.dniClient = dniClient;
        this.diesOcupacio = diesOcupacio;
        this.posicioAmarrament = posicioAmarrament;
        this.vaixell = vaixell;
    }
    
    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public void setDniClient(String dniClient) {
        this.dniClient = dniClient;
    }

    public void setDiesOcupacio(int diesOcupacio) {
        this.diesOcupacio = diesOcupacio;
    }

    public void setPosicioAmarrament(int posicioAmarrament) {
        this.posicioAmarrament = posicioAmarrament;
    }

    public void setVaixell(Vaixell vaixell) {
        this.vaixell = vaixell;
    }

    public String getNomClient() {
        return nomClient;
    }

    public String getDniClient() {
        return dniClient;
    }

    public int getDiesOcupacio() {
        return diesOcupacio;
    }

    public int getPosicioAmarrament() {
        return posicioAmarrament;
    }

    public Vaixell getVaixell() {
        return vaixell;
    }
    public double getPreuLloguer(){
        double precioLloguer = this.getDiesOcupacio() * this.getVaixell().getFactor();
        System.out.printf("El preu del lloguer es de: %.2f€", precioLloguer);
        return precioLloguer;
        
    }
}
