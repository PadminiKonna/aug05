package pack3;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private static final String FILE_NAME = "employees.dat";

    // Write Employee objects to file
    public void writeEmployeesToFile(List<Employee> employees) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(employees);
            System.out.println("Employees written to file successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read Employee objects from file
    @SuppressWarnings("unchecked")
    public List<Employee> readEmployeesFromFile() {
        List<Employee> employees = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            employees = (List<Employee>) ois.readObject();
            System.out.println("Employees read from file successfully.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return employees;
    }
}
