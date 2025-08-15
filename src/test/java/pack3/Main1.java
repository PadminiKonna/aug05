package pack3;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        EmployeeService1 service = new EmployeeService1();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Employee Management Menu ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Display by Insurance Scheme");
            System.out.println("3. Delete Employee");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline1
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Insurance Scheme: ");
                    String scheme = sc.nextLine();

                    service.addEmployee(new Employee1(id, name, salary, scheme));
                    break;

                case 2:
                    System.out.print("Enter Insurance Scheme to search: ");
                    sc.nextLine();
                    String searchScheme = sc.nextLine();
                    service.displayByScheme(searchScheme);
                    break;

                case 3:
                    System.out.print("Enter Employee ID to delete: ");
                    int delId = sc.nextInt();
                    service.deleteEmployee(delId);
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
