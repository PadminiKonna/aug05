package pack3;

public class Employee1 {
    private int id;
    private String name;
    private double salary;
    private String insuranceScheme;

    public Employee1(int id, String name, double salary, String insuranceScheme) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.insuranceScheme = insuranceScheme;
    }

    public int getId() {
        return id;
    }

    public String getInsuranceScheme() {
        return insuranceScheme;
    }

    @Override
    public String toString() {
        return "Employee [ID=" + id + ", Name=" + name + ", Salary=" + salary +
               ", InsuranceScheme=" + insuranceScheme + "]";
    }
}

