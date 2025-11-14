package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Circle;
import model.Rectangle;
import model.Shape;

public class ShapeDAO {

    public static List<Shape> fileToShapes() {
            // Implementa el mètode reutilitzant "lineToShape"
            // El mètode ha de llegir el fitxer "shapes.txt" i retornar una llista de figures.
            List<Shape> listaFiguras = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader("shapes.txt"))){
                String linea;
                while((linea = br.readLine()) != null){
                    Shape shape = lineToShape(linea);
                    listaFiguras.add(shape);
                }
            } catch (IOException ex) {
                Logger.getLogger(ShapeDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        return listaFiguras;
    }

    public static void shapesToFile(List<Shape> llista) {
        // Implementa el mètode reutilitzant "printHTMLTop", "PrintHTMLBottom" i "toSVG"
        // El mètode ha de crear o sobrescriure el fitxer "shapes.html" que es trobarà a la mateixa carpeta que "shapes.txt"

    }

    private static Shape lineToShape(String linia) {
        String[] dades = linia.split(" ");
        if (dades[0].equals("circle")) {
            return new Circle(toInt(dades[1]), toInt(dades[2]), toInt(dades[3]), dades[4], toInt(dades[5]), dades[6]);
        }
        return new Rectangle(toInt(dades[1]), toInt(dades[2]), toInt(dades[3]), toInt(dades[4]), dades[5], toInt(dades[6]), dades[7]);
    }

    private static int toInt(String s) {
        return Integer.parseInt(s);
    }

    private static String printHTMLTop() {
        return "<html>\n"
                + "<head><title>Figures</title></head>\n"
                + "<body>\n"
                + "<svg width='1000' height='1000'>\n";
    }

    private static String printHTMLBottom() {
        return "</svg>\n"
                + "</body>\n"
                + "</html>";
    }
}
