// Vehicle class - Parent class
class Vehicle {
    private String brand;
    private int speed;
    
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    
    public void displayVehicleInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
    
    public String getBrand() {
        return brand;
    }
    
    public int getSpeed() {
        return speed;
    }
}

// Car class - Child class extending Vehicle
public class car extends Vehicle {
    private String fuelType;
    
    public car(String brand, int speed, String fuelType) {
        super(brand, speed);
        this.fuelType = fuelType;
    }
    
    public void displayFullDetails() {
        System.out.println("=== CAR DETAILS ===");
        displayVehicleInfo();
        System.out.println("Fuel Type: " + fuelType);
    }
    
    public static void main(String[] args) {
        car car1 = new car("BMW", 200, "Petrol");
        car1.displayFullDetails();
        
        System.out.println("\n=== ANOTHER CAR ===");
        car car2 = new car("Tesla", 220, "Electric");
        car2.displayFullDetails();
        
        System.out.println("\n=== THIRD CAR ===");
        car car3 = new car("Audi", 210, "Diesel");
        car3.displayFullDetails();
    }
}
