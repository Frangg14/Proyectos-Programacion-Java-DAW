package a72.joc;

import a72.util.GestorIO;
import a72.util.Interval;

public class Coordenada {
    private int fila;
    private int columna;
    private final static Interval LIMITES = new Interval(1,3);

    public Coordenada() {
        this.fila = 0;
        this.columna = 0;
    }

    public Coordenada(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }
    
    public boolean validar(){
        return this.getFila() < 4 && this.getColumna() < 4  && this.getFila() > 0 && this.getColumna() > 0;
    }

    public void recoger(){
        GestorIO cs = new GestorIO();
        boolean error;
        do{
        cs.out("Introduce un número para la fila: ");
        this.fila = cs.inInt();
        error = !LIMITES.inclou(this.fila);
        if(error){
                cs.out("No puede haber una opción que no sea entre 1 y 3");
            }
        cs.out("Introduce un número para la columna: ");
        this.columna = cs.inInt();
        error = !LIMITES.inclou(this.columna);
        if(error){
                cs.out("No puede haber una opción que no sea entre 1 y 3");
            }
        }while(error);
    }
}
