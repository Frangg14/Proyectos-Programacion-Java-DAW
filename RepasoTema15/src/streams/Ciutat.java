/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package streams;

import java.util.List;
import java.util.stream.IntStream;

public class Ciutat {
    private final String nom;
    private final String provincia;
    private final List<Double> temperaturesMinimes;
    private final List<Double> temperaturesMaximes;

    public Ciutat(String nom, String provincia, List<Double> temperaturesMinimes, List<Double> temperaturesMaximes) {
        this.nom = nom;
        this.provincia = provincia;
        this.temperaturesMinimes = temperaturesMinimes;
        this.temperaturesMaximes = temperaturesMaximes;
    }
    
     public String getNom() {
        return nom;
    }

    public String getProvincia() {
        return provincia;
    }

    public List<Double> getTemperaturesMinimes() {
        return temperaturesMinimes;
    }

    public List<Double> getTemperaturesMaximes() {
        return temperaturesMaximes;
    }

    public List<Double> getTemperaturesMitjanes() {
        return IntStream.range(0, temperaturesMinimes.size())
                .boxed()
                .map(i -> (temperaturesMinimes.get(i) + temperaturesMaximes.get(i)) / 2)
                .toList();
    }

    @Override
    public String toString() {
        return "Ciutat{" +
                "nom='" + nom + '\'' +
                ", provincia='" + provincia + '\'' +
                ", temperaturesMinimes=" + temperaturesMinimes +
                ", temperaturesMaximes=" + temperaturesMaximes +
                '}';
    }
}
