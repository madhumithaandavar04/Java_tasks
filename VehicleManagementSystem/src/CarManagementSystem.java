import java.util.HashMap;
import java.util.Scanner;

/**
 * @author madhumitha
 * @version 1.0
 */
abstract class Vehicle {
    String brand;
    Vehicle(String brand) {
        setBrand(brand);
    }
    /**
     * set brand of the car
     */
    void setBrand(String brand) {
        this.brand = brand;
    }
    /**
     * display car information
     */
    void displayInfo() {
        System.out.println("Brand:" + brand);
    }
}
abstract class Car extends Vehicle {
    static int counter = 0;
    int vehicleNumber;
    int doors;
    String fuelType;
    Car(String brand, int doors, String fuelType) {
        this.vehicleNumber = ++counter;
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
        System.out.println("Doors:" + doors + "\n" + "Fuel Type : " + fuelType);
    }
}
class ElectricCar extends Car {
    int vehicleNo;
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
        System.out.println("Battery Efficiency:" + battery + "km/kwh");
    }
}
class PetrolCar extends Car {
    int vehicleNo;
    int mileage;
    PetrolCar(String brand, int doors, String fuelType, int mileage) {
        super(brand, doors, fuelType);
        this.mileage = mileage;
    }
    /**
     * displaying the information about the petrolcar
     */
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Mileage:" + this.mileage + "km/l");
    }
}
class DieselCar extends Car {
    int vehicleNo;
    int mileage;
    DieselCar(String brand, int doors, String fuelType, int mileage) {
        super(brand, doors, fuelType);
        this.mileage = mileage;
    }
    /**
     * displaying the information about the petrolcar
     */
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Mileage:" + this.mileage + "km/l");
    }
}

class CarFactory {
    public static Car getCar(String type, String brand, int doors, String fuelType, int speciality) {
        if (type == null) {
            return null;
        }
        return switch (type) {
            case "electric" -> new ElectricCar(brand, doors, fuelType, speciality);
            case "petrol" -> new PetrolCar(brand, doors, fuelType, speciality);
            case "diesel" -> new DieselCar(brand, doors, fuelType, speciality);
            default -> null;
        };
    }
}

public class CarManagementSystem {
    static HashMap<Integer, Car> cars = new HashMap<>();
    Scanner sc = new Scanner(System.in);
    /**
     *
     * @param car
     */
    public void createCar(String car) {
        String type = car.toLowerCase();
        if (!type.equals("petrol") && !car.equals("diesel") && !car.equals("electric")) {
            System.out.println("Enter correct types :[petrol,diesel,electric");
            return;
        }
        try {
            System.out.println("Enter brand : ");
            String brand = sc.nextLine().trim();
            if (brand.isEmpty()) {
                System.out.println("brand is missing");
                return;
            }
            System.out.println("Enter no of doors : ");
            int doors = Integer.parseInt(sc.nextLine().trim());
            System.out.println("Enter FuelType:");
            String fuelType = sc.nextLine();
            System.out.println("Enter mileage/battery capacity:");
            int mileage = Integer.parseInt(sc.nextLine().trim());
            Car createdCar = CarFactory.getCar(car, brand, doors, fuelType, mileage);
            cars.put(createdCar.vehicleNumber, createdCar);
            System.out.println("Car has successfully created .Your car number is " + createdCar.vehicleNumber);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Enter number for doors and mileage");
        } catch (Exception e) {
            System.out.println("Error occurred while creating the car");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CarManagementSystem vehicle = new CarManagementSystem();
        boolean run = true;
        while (run) {
            System.out.println("-------Vehicle management System---------\n Enter the choice :\n 1.create car \n 2.Show car details by id \n 3.Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                System.out.println("Enter your car type: [petrol,electric,diesel]");
                String carType = sc.nextLine();
                vehicle.createCar(carType);
            } else if (choice == 2) {
                System.out.println("Enter your car number");
                Integer carNo = sc.nextInt();
                if (cars.containsKey(carNo)) {
                    Car car = cars.get(carNo);
                    car.displayInfo();
                } else {
                    System.out.println("Car not found");
                }
            } else if (choice == 3) {
                run = false;
                System.out.println("-----------Thank you-------------");
            } else {
                System.out.println("Enter correct choice");
            }
        }
    }
}
