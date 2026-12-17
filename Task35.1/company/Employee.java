package company;

public class Employee {

    private int id;
    private String name;
    protected double salary;

    public static final String COMPANY_NAME = "ABC Technologies";

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public double calculateSalary() {
        return salary;
    }

    public final void displayCompany() {
        System.out.println("Company Name: " + COMPANY_NAME);
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + salary);
    }
}
