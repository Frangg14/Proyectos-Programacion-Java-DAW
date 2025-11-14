package principal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Scanner;
import model.Producte;
import model.ProducteDAO;

public class Principal {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int opcio = 0;
        do {
            try {
                menu();
                opcio = teclat.nextInt();
                teclat.nextLine();
                executarOpcio(opcio);
            } catch (InputMismatchException e) {
                System.out.println("ERROR. Tipus de dada incorrecta.");
                teclat.nextLine();
            }
        } while (opcio != 5);
    }

    public static void menu() {
        System.out.println();
        System.out.println("---------Menú---------");
        System.out.println("1. Mostrar productes");
        System.out.println("2. Afegir producte");
        System.out.println("3. Modificar producte");
        System.out.println("4. Esborrar producte");
        System.out.println("5. Eixir");
        System.out.print("Introdueix opció [1-5]: ");
    }

    private static void executarOpcio(int opcio) {
        switch (opcio) {
            case 1:
                mostrarProductes();
                break;
            case 2:
                afegirProducte();
                break;
            case 3:
                modificarProducte();
                break;
            case 4:
                eliminarProducte();
                break;

        }
    }

    public static void mostrarProductes() {
        ArrayList<Producte> productes = ProducteDAO.getAll();
        Collections.sort(productes);
        System.out.println("Codi\tNom\t\tPreu\tIva\tPVP");
        System.out.println("--------------------------------------------");
        for (Producte p : productes) {
            System.out.printf("%d\t%s\t%.2f€\t%d%%\t%.2f€\n", p.getCodi(), p.getNom(), p.getPreu(), p.getIva(), p.getPVP());
        }

    }

    public static Producte recollirProducte() {
        Scanner teclat = new Scanner(System.in);
        System.out.print("Introdueix codi: ");
        int codi = teclat.nextInt();
        teclat.nextLine();
        System.out.print("Introdueix nom: ");
        String nom = teclat.nextLine();
        System.out.print("Introdueix preu: ");
        double preu = teclat.nextDouble();
        teclat.nextLine();
        System.out.print("Introdueix IVA: ");
        int iva = teclat.nextInt();
        teclat.nextLine();
        return new Producte(codi, nom, preu, iva);

    }

    public static void afegirProducte() {
        ArrayList<Producte> productes = ProducteDAO.getAll();
        try {
            Producte p = recollirProducte();
            if (productes.contains(p)) {
                throw new Exception("No s'ha afegit el producte: Codi repetit.");
            }
            productes.add(p);
            Collections.sort(productes);
            ProducteDAO.persist(productes);
            System.out.println("Producte afegit correctament.");

        } catch (InputMismatchException e) {
            System.out.println("No s'ha afegit el producte: Error de tipus de dades.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarProducte() {
        ArrayList<Producte> productes = ProducteDAO.getAll();
        try {
            Producte p = recollirProducte();
            int index = productes.indexOf(p);
            if (index < 0) {
                throw new Exception("No s'ha modificat el producte. Codi inexistent");
            }
            productes.set(index, p);
            Collections.sort(productes);
            ProducteDAO.persist(productes);
            System.out.println("Producte modificat correctament.");

        } catch (InputMismatchException e) {
            System.out.println("No s'ha afegit el producte: Error de tipus de dades.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void eliminarProducte() {
        Scanner teclat = new Scanner(System.in);
        ArrayList<Producte> productes = ProducteDAO.getAll();
        System.out.print("Introdueix codi a esborrar: ");
        try {
            int codi = teclat.nextInt();
            teclat.nextLine();
            if (!productes.remove(new Producte(codi, null, 0, 0))) {
                throw new Exception("No s'ha eliminat el producte. Codi inexistent.");
            }
            ProducteDAO.persist(productes);
            System.out.println("Producte " + codi + " eliminat correctament");
        } catch (InputMismatchException e) {
            System.out.println("No s'ha eliminat el producte: Error de tipus de dades.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

}
