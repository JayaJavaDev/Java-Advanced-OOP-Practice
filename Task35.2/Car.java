public class Car extends Vehicle {

    public Car(String brand, double rentPerDay) {
        super(brand, rentPerDay);
    }

    @Override
    public double calculateRent(int days) {
        return rentPerDay * days;
    }

    public void showCarType() {
        System.out.println("Car Type: Sedan");
    }
}
