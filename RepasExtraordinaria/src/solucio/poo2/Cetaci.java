package solucio.poo2;

import poo.*;

public class Cetaci extends CriaturaMarina{
    private final int longitud;

    public Cetaci(int longitud, String nom, int edat) {
        super(nom, edat);
        this.longitud = longitud;
    }

    @Override
    public String getTipus() {
        return "Cetaci";
    }
    @Override
    public void nadar() {
        System.out.println("Nadant ràpidament.");
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentant-me de peixos.");
    }

    public void respirar() {
        System.out.println("Respirant a través de l'espitllera.");
    }

    @Override
    public String toString() {
        return super.toString() + ", longitud=" + longitud;
    }
}
