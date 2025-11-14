/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a72.joc;

import a72.joc.enums.EstatCasella;
import a72.util.GestorIO;

public class Tablero {
    private static final int DIMENSION = 3;
    private EstatCasella[][] casillas;

    public Tablero(EstatCasella[][] casillas) {
        this.casillas = new EstatCasella[DIMENSION][DIMENSION];
    }
    
    public void mostrar(Tablero tablero){
        GestorIO cs = new GestorIO();
        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                cs.out(casillas[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public boolean hayTresEnRaya(EstatCasella jugador){
        for (int i = 0; i < DIMENSION; i++) {
            if (casillas[i][0] == jugador && casillas[i][1] == jugador && casillas[i][2] == jugador) {
            return true;
            }
        }
        
        for (int j = 0; j < DIMENSION; j++) {
            if (casillas[0][j] == jugador && casillas[1][j] == jugador && casillas[2][j] == jugador) {
            return true;
            }
        }
        
        if (casillas[0][0] == jugador && casillas[1][1] == jugador && casillas[2][2] == jugador) {
        return true;
        }

        if (casillas[0][2] == jugador && casillas[1][1] == jugador && casillas[2][0] == jugador) {
        return true;
        }
        
        return false;
    }
}
