package exercici1;

import java.util.List;
import java.util.Optional;

public class EmployeeRepository {

    private static final List<Employee> employees = List.of(
            new Employee(1, "Joan", "Carrer principal, 26A"),
            new Employee(2, "Maria", "Avda. de la llibertat 123"),
            new Employee(1284, "David", null),
            new Employee(1285, "Laura", "  ")
    );

    public static Employee getEmployeById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
    
    public static Optional<Employee> getOptionalEmployeeById(int id){
        return employees.stream()
                .filter(e -> e.getId() == id)
                .findAny();
    }

}
