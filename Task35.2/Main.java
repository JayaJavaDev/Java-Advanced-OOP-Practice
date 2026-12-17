public class Main {

    public static void main(String[] args) {

        System.out.println("===== VEHICLE RENTAL SYSTEM =====");
        System.out.println();

       
        Vehicle car = new Car("Toyota", 1000);
        Vehicle bike = new Bike("Yamaha", 500);

        int carDays = 3;
        int bikeDays = 2;

        System.out.println("Car Details:");
        System.out.println("Brand: " + car.brand);
        System.out.println("Rental Days: " + carDays);
        System.out.println("Total Rent: " + car.calculateRent(carDays));

        System.out.println();

        System.out.println("Bike Details:");
        System.out.println("Brand: " + bike.brand);
        System.out.println("Rental Days: " + bikeDays);
        System.out.println("Total Rent: " + bike.calculateRent(bikeDays));

        
        System.out.println();
        System.out.println("===== DOWNCASTING =====");

        if (car instanceof Car) {
            Car myCar = (Car) car;
            myCar.showCarType();
        }

        
        System.out.println();
        System.out.println("===== WRAPPER CLASS =====");

        String value = "100";

        int number = Integer.parseInt(value);
        Integer convertedNumber = Integer.valueOf(value);

        System.out.println("String Value: " + value);
        System.out.println("Converted Integer: " + number);

        // Autoboxing
        System.out.println();
        System.out.println("===== AUTOBOXING =====");

        int primitiveValue = 50;
        Integer wrapperValue = primitiveValue;

        System.out.println("Primitive Value: " + primitiveValue);
        System.out.println("Wrapper Value: " + wrapperValue);

        // Auto-unboxing
        System.out.println();
        System.out.println("===== AUTO-UNBOXING =====");

        Integer wrapperNumber = 75;
        int primitiveNumber = wrapperNumber.intValue();

        System.out.println("Wrapper Value: " + wrapperNumber);
        System.out.println("Primitive Value: " + primitiveNumber);
    }
}
