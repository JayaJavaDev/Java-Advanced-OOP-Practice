public class Bike extends Vehicle {

    public Bike(String brand, double rentPerDay) {
        super(brand, rentPerDay);
    }

    @Override
    public double calculateRent(int days) {
        return rentPerDay * days;
    }
}
