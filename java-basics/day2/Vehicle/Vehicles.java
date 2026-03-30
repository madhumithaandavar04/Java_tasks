package Vehicle;

/**
 * @author madhumitha
 * @version 1.0
 */
abstract class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    /**
     * @return void
     */
    void displayInfo() {
        System.out.println("Brand:" + brand);
    }
}

abstract class Car extends Vehicle {
    int doors;
    String fuelType;

    Car(String brand, int doors, String fuelType) {
        super(brand);
        this.doors = doors;
        this.fuelType = fuelType;

    }

    /**
     * displaying the information about the car
     */
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Doors:" + doors);
    }

}

class ElectricCar extends Car {
    int battery;

    ElectricCar(String brand, int doors, String fuelType, int battery) {
        super(brand, doors, fuelType);
        this.battery = battery;
    }

    /**
     * displaying the information about the electric car
     */
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Capacity:" + battery + "kilowatt per hour");
    }
}

class PetrolCar extends Car {

    int petrolTankCapacity;

    PetrolCar(String brand, int doors, String fuelType, int petrolTankCapacity) {
        super(brand, doors, fuelType);
        this.petrolTankCapacity = petrolTankCapacity;

    }

    /**
     * displaying the information about the petrolcar
     */
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("PetrolTank Capacity:" + petrolTankCapacity);
    }
}

public class Vehicles {
    public static void main(String[] args) {
        System.out.println("-------Vehicle management System---------");
        ElectricCar tesla = new ElectricCar("tesla", 4, "Electricity", 100);
        PetrolCar petrolcar=new PetrolCar("car1", 4, "petrol", 80);
        tesla.displayInfo();
        petrolcar.displayInfo();
    }
}
