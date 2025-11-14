package solucio.poo;

import poo.*;

public class Peix extends CriaturaMarina{
    private final String color;

    public Peix(String color, String nom, int edat) {
        super(nom, edat);
        this.color = color;
    }

    @Override
    public String getTipus() {
        return "Peix";
    }

    @Override
    public void nadar() {
        System.out.println("Nadant.");
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentant-me.");
    }

    public void amagarse() {
        System.out.println("Amagant-me.");
    }

    @Override
    public String toString() {
        return super.toString() + ", color=" + color;
    }
}
