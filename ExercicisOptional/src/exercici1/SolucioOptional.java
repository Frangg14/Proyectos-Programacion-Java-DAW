
package exercici1;

import java.util.Optional;
import java.util.function.Predicate;

/**
 * 
 * Volem buscar un empleat en la nostra llista d'empleats a partir de la seua ID. 
 * Volem retornar la seua direcció en majúscules i sense blancs als extrems (sempre que existisca i no estiga en blanc)
 * Si no existeix l'empleat, no existeix la seua direcció o està en blanc, retornarem el text "No trobada".
 */

public class SolucioOptional {
    public static void main(String[] args) {
           Optional<String> dir = EmployeeRepository.getOptionalEmployeeById(1)
                   .map(Employee::getAddress)
                   .map(String::toUpperCase)
                   .orElse(() -> System.out.println("No encontrado"));
        
    }
    
}
