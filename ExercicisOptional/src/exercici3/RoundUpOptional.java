
package exercici3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Optional;

public class RoundUpOptional {
    public static Optional<BigDecimal> arrodonir(Object entrada, int escala){
        // implementar
        return null;
    }


private static BigDecimal toBigDecimal(String string) {
        try {
            return new BigDecimal(string);
        } catch (Exception e) {
            return null;
        }
    }

}