package polimorfisme;

import figura.*;
import java.util.Random;
import persona.*;

public class Test {

    public static void main(String[] args) {
        // Polimorfisme -> Relaxació del sistema de tipus. 
        // Permet assignar a una referència d'una classe, un objecte de la mateixa classe o derivada.
        
        Persona persona1 = new Persona("45874621V", "Toni", 28); // Ací no hi ha polimorfisme.
        Alumne alumne1 = new Alumne(94812, "1DAW", "45551879T", "Paula", 34); // Ací tampoc.
        
        Persona persona2 = alumne1; // Polimorfisme.
        // La línia anterior és equivalent a: Persona persona2 = new Alumne(1, "1DAW", "45551879T", "Paula", 34);   
        // Es fa una conversió (UPCASTING) implícita a Persona. El que fa Java és: Persona persona2 = (Persona)alumne1;
        
        Persona persona3 = new Treballador("Vodafone", "Teleoperadora", "74985452X", "Carla", 48);
        
        //----- Pèrdua d'identitat -----
        //System.out.println(persona1.getEstudis());
        //System.out.println(alumne1.getEstudis());
        //System.out.println(persona2.getEstudis());
        //System.out.println(persona3.getEstudis());
        // DOWNCASTING?
        
        // ----- Comportament dels mètodes -----
        //persona1.saludar(); 
        //alumne1.saludar();
        //persona2.saludar();
        //persona3.saludar();
        
        // ---- Tipus dinàmics? Quan utilitzar-los? ----
        // Quan necessitem que una variable puga contindre dinstints tipus d'objectes al llarg de l'execució:
        Persona persona4 = (Math.random() < .5) 
                ? new Alumne(255, "1SMR", "11854792X", "Màrio", 23) 
                : new Treballador("Telepizza", "repartidor", "11854792X", "Màrio", 23);
        //persona4.saludar();
        
        // Quan volem guardar una col·lecció d'objectes de distints tipus amb un mateix comportament.
        Persona[] persones = {
            new Treballador("Inditex", "Cap de RRHH", "56987461K", "Sara", 49),
            new Alumne(65, "4ESO", "468142541H", "Ignasi", 16),
            new Treballador("Teralco Group", "Junior Java Developer", "36658792L", "Raquel", 31)
        };
        
        for (int i = 0; i < persones.length; i++) {
            //persones[i].saludar();
        }
        
        // Amb el que he vist, té ara més sentit l'ús de classes abstractes, ja que defineixen un comportament comú
        // De tal manera que podem crear variables o col·leccions d'una classe abstracta que contindrà objectes concrets derivats d'ella.
        
        Figura[] figures = new Figura[3];
        figures[0] = new Cercle(5, "verd");
        figures[1] = new Rectangle(10, 2, "groc");
        //figures[2] = new Triangle(5, 7, 3, "taronja");
        
        // Podem aplicar el comportament comú a totes les figures, i s'executa el de la classe concreta.
        //System.out.println(figures[0]);
        //System.out.println(figures[1]);
        
        //System.out.println(figures[0].getArea());
        //System.out.println(figures[1].getArea());
        
        // ATENCIÓ AMB LA PÈRDUA D'IDENTITAT!!!!!!
        //System.out.println(figures[0].getRadi());
        
        // VOLEM RECORRER L'ARRAY IMPRIMINT EL PERÍMETRE. I IMPRIMINT EL RADI?
        // UPCASTING I DOWNCASTING?
        
        // Hem de tindre en compte que també pot haver-hi polimorfisme en paràmetres d'entrada i eixida:
        //System.out.println(generarPersona("00000000A", "Pere", 35, true));
        //System.out.println(generarPersona("11111111B", "Laura", 32, false));
        
        // També hi ha perdua d'identitat ja que retorna un Persona:
        //generarPersona("00000000A", "Pere", 35, true).saludar();
        //generarPersona("00000000A", "Pere", 35, true).getEmpresa();
        
        // També és molt útil en paràmetres d'entrada
        Cercle cercle = new Cercle(1, "blau");
        Rectangle rectangle = new Rectangle(2, 4, "blanc");
        
        //System.out.println("Suma de les àrees: " + sumarArees(cercle, rectangle));
        
        // Crea ara una figura "Rombe" que té els atribus "diagonalMajor" i "diagonalMenor" i prova el mètode anterior
        
    }
    
    public static Persona generarPersona(String dni, String nom, int edat, boolean esTreballadora){
        return esTreballadora
                ? new Treballador("empresa s.a.", "assalariat", dni, nom, edat)
                : new Alumne(new Random().nextInt(1000), "desconeguts", dni, nom, edat);
    }
    
    public static double sumarArees(Figura f1, Figura f2){
        // Recorda que hi ha pèrdua d'identitat. No podem fer f1.getRadi() encara que f1 siga un "new Cercle"
        return f1.getArea() + f2.getArea();
    }
    
}
