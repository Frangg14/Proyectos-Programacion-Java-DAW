package model;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class ProducteDAO {

    public static ArrayList<Producte> getAll() {
        ArrayList<Producte> productes = new ArrayList<>();
        Object aux;
        try ( ObjectInputStream ois = new ObjectInputStream(new FileInputStream("src/model/productes.dat"))) {
           while(true){
               aux = ois.readObject();
               productes.add((Producte) aux);
           }
        } catch (EOFException ex) {
            
        } catch(ClassNotFoundException ex){
            System.out.println("ERROR: classe no trobada");
        } catch (IOException ex) {
        }
        return productes;
    }
    
    
    public static void persist(ArrayList<Producte> productes){
        try ( ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src/model/productes.dat"))) {
            for (Producte producte : productes) {
                System.out.println("P: " + producte);
                oos.writeObject(producte);
            }
            oos.flush();
        } catch (IOException ex) {
        }
    }
}
