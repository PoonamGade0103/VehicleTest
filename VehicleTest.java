// Base class
class Vehicle {
    String brand;
    String model;

    // Constructor
    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // Method to display info
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
    }
}

// Derived class: Car
class Car extends Vehicle {
    int numberOfDoors;

    public Car(String brand, String model, int numberOfDoors) {
        super(brand, model);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

// Derived class: MotorCycle
class MotorCycle extends Vehicle {
    boolean hasCarrier;

    public MotorCycle(String brand, String model, boolean hasCarrier) {
        super(brand, model);
        this.hasCarrier = hasCarrier;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has Carrier: " + (hasCarrier ? "Yes" : "No"));
    }
}

// Main class to test
public class VehicleTest{
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", "Camry", 4);
        Vehicle bike = new MotorCycle("Honda", "CBR", true);

        System.out.println("Car Details:");
        car.displayInfo();

        System.out.println("\nMotorCycle Details:");
        bike.displayInfo();
    }
}
