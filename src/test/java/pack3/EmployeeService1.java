package pack3;

import java.util.HashMap;
import java.util.Map;

public class EmployeeService1 {
    private Map<Integer, Employee1> employeeMap = new HashMap<>();

    // Add employee
    public void addEmployee(Employee1 emp) {
        employeeMap.put(emp.getId(), emp);
        System.out.println("Employee added successfully.");
    }

    // Display employees based on Insurance Scheme
    public void displayByScheme(String scheme) {
        boolean found = false;
        for (Employee1 emp : employeeMap.values()) {
            if (emp.getInsuranceScheme().equalsIgnoreCase(scheme)) {
                System.out.println(emp);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for scheme: " + scheme);
        }
    }

    // Delete employee by ID
    public void deleteEmployee(int id) {
        if (employeeMap.remove(id) != null) {
            System.out.println("Employee removed successfully.");
        } else {
            System.out.println("No employee found with ID: " + id);
        }
    }
}
