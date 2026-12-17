package company;

public class Developer extends Employee {

    private double bonus = 5000;

    public Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public double calculateSalary() {
        return salary + bonus;
    }

    public void displayDeveloper() {
        displayDetails();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}
