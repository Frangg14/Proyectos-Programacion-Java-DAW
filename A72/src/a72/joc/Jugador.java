/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a72.joc;

import a72.joc.enums.EstatCasella;
import a72.util.GestorIO;

public class Jugador {
    private EstatCasella color;

    public Jugador(EstatCasella color) {
        this.color = color;
    }
    
    public void cantarVictoria(){
        GestorIO cs = new GestorIO();
        cs.out("El jugador " + color + " ha ganado la partida!");
    }
    
    public String errorPosada(Tablero tablero, Coordenada coordenada){
        
    }
    
    
}
