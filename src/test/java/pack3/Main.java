package pack3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        // Create Employee list
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Alice", 50000));
        employees.add(new Employee(102, "Bob", 60000));
        employees.add(new Employee(103, "Charlie", 70000));

        // Write to file
        service.writeEmployeesToFile(employees);

        // Read from file
        List<Employee> readEmployees = service.readEmployeesFromFile();

        // Display in console
        System.out.println("Employee details read from file:");
        for (Employee emp : readEmployees) {
            System.out.println(emp);
        }
    }
}

