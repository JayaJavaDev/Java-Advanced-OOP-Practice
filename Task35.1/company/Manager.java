package company;

public class Manager extends Employee {

    private double bonus = 10000;

    public Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public double calculateSalary() {
        return salary + bonus;
    }

    public void displayManager() {
        displayDetails();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}
