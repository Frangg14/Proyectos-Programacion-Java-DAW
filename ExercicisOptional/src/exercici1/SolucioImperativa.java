
package exercici1;

/**
 * 
 * Volem buscar un empleat en la nostra llista d'empleats a partir de la seua ID. 
 * Volem retornar la seua direcció en majúscules i sense blancs als extrems (sempre que existisca i no estiga en blanc)
 * Si no existeix l'empleat, no existeix la seua direcció o està en blanc, retornarem el text "No trobada".
 * 
 * Es demana implementar la solució funcional, fent ús d'Optional (EmployeeRepository.getOptionalEmployeeById)
 */

public class SolucioImperativa {
    public static void main(String[] args) {
        String finalAddress = "No trobada";
        Employee empleat = EmployeeRepository.getEmployeById(1284);
        if(empleat != null && empleat.getAddress() != null && !empleat.getAddress().isBlank()){
            finalAddress = empleat.getAddress().trim().toUpperCase();
        }
        
        System.out.println(finalAddress);
        
    }
    
}
