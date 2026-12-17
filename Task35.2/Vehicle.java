public class Vehicle {

    protected String brand;
    protected double rentPerDay;

    public Vehicle(String brand, double rentPerDay) {
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    public double calculateRent(int days) {
        return rentPerDay * days;
    }
}
