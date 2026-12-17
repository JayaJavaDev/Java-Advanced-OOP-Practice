package application;
import company.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== EMPLOYEE MANAGEMENT SYSTEM =====");
        System.out.println();

        Employee developer = new Developer(101, "Arun", 30000);
        Employee manager = new Manager(102, "Priya", 50000);

        developer.displayCompany();

        System.out.println("\nDeveloper Details:");
        developer.displayDetails();
        System.out.println("Bonus: 5000");
        System.out.println("Total Salary: " + developer.calculateSalary());

        System.out.println("\nManager Details:");
        manager.displayDetails();
        System.out.println("Bonus: 10000");
        System.out.println("Total Salary: " + manager.calculateSalary());
    }
}