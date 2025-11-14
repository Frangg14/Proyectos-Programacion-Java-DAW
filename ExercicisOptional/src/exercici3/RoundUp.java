package exercici3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
     * Obté l'String a partir de l'entrada "Object" i transforma'l en BigDecimal. 
     * A més, estableix la seua escala segons el paràmetre donat i aplica-li l'arrodoniment a l'alça. 
     * - Quan l'entrada és nul·la, retorna null.
     * - Quan toString() de l'entrada retorna null, buit o espais en blanc, retorna null. 
     * - Quan la cadena toString() de l'entrada no és en format numèric, retorna null
     * 
     * Es demana reimplementar el mètode utilitzant Optional i programació funcional en comptes d'imperativa.
     */


public class RoundUp {

    public static BigDecimal arrodonir(Object entrada, int escala) {
        final String valorString = Objects.toString(entrada, "");
        if (valorString.isBlank()) {
            return null;
        }
        try{
            final BigDecimal numero = new BigDecimal(valorString);
            return numero.setScale(escala, RoundingMode.HALF_UP);
        }
        catch(Exception e){
            return null;
        }

    }

}
