package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ProducteDAO {

    public static ArrayList<Producte> getAll() {
        ArrayList<Producte> productes = new ArrayList<>();
        try ( BufferedReader br = new BufferedReader(new FileReader("src/model/productes.csv"))) {
            String linia = br.readLine();
            while (linia != null) {
                productes.add(Producte.toProducte(linia));
                linia = br.readLine();
            }
        } catch (IOException ex) {
            
        }
        return productes;
    }

    public static void persist(ArrayList<Producte> productes) {
        try ( BufferedWriter bw = new BufferedWriter(new FileWriter("src/model/productes.csv"))) {
            for (Producte producte : productes) {
                bw.write(producte.toLinia());
                bw.newLine();
            }
            bw.flush();
        } catch (IOException ex) {
            
        }
    }
}
