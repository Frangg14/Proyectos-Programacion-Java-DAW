/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author frane
 */
public class Producto {
    private String nom;
    private double preuUnitari;
    private int iva;
    private int quantitat;

    public Producto(String nom, double preuUnitari, int iva, int quantitat) {
        this.nom = nom;
        this.preuUnitari = preuUnitari;
        this.iva = iva;
        this.quantitat = quantitat;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPreuUnitari() {
        return preuUnitari;
    }

    public void setPreuUnitari(double preuUnitari) {
        this.preuUnitari = preuUnitari;
    }

    public int getIva() {
        return iva;
    }

    public void setIva(int iva) {
        this.iva = iva;
    }

    public int getQuantitat() {
        return quantitat;
    }

    public void setQuantitat(int quantitat) {
        this.quantitat = quantitat;
    }
    
    public double getPreuTotal(){
        double preuTotal = (this.preuUnitari + (this.preuUnitari * (this.iva/100))) * this.quantitat;
        return preuTotal;
    }
}
