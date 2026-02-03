// Vehicle class - Parent class
abstract class Vehicle {
    protected String brand;
    protected String model;
    protected boolean isRunning;
    
    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.isRunning = false;
    }
    
    public abstract void start();
    
    public abstract void stop();
    
    public boolean isRunning() {
        return isRunning;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public String getModel() {
        return model;
    }
}

// Car class - Child class overriding start()
class Car extends Vehicle {
    private int numOfDoors;
    
    public Car(String brand, String model, int doors) {
        super(brand, model);
        this.numOfDoors = doors;
    }
    
    @Override
    public void start() {
        isRunning = true;
        System.out.println(brand + " " + model + " (Car) is starting...");
        System.out.println("Engine cranking...");
        System.out.println("Car started successfully!");
    }
    
    @Override
    public void stop() {
        isRunning = false;
        System.out.println(brand + " " + model + " (Car) is stopping...");
    }
    
    public void displayInfo() {
        System.out.println("Vehicle Type: Car");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Number of Doors: " + numOfDoors);
    }
}

// Bike class - Child class overriding start()
class Bike extends Vehicle {
    private String bikeType; // Cruiser, Sport, etc.
    
    public Bike(String brand, String model, String type) {
        super(brand, model);
        this.bikeType = type;
    }
    
    @Override
    public void start() {
        isRunning = true;
        System.out.println(brand + " " + model + " (" + bikeType + ") is starting...");
        System.out.println("Ignition ON...");
        System.out.println("Bike engine roared to life!");
    }
    
    @Override
    public void stop() {
        isRunning = false;
        System.out.println(brand + " " + model + " (Bike) is stopping...");
    }
    
    public void displayInfo() {
        System.out.println("Vehicle Type: Bike");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Type: " + bikeType);
    }
}

// Truck class - Another override example
public class Truck extends Vehicle {
    private double loadCapacity;
    
    public Truck(String brand, String model, double capacity) {
        super(brand, model);
        this.loadCapacity = capacity;
    }
    
    @Override
    public void start() {
        isRunning = true;
        System.out.println(brand + " " + model + " (Truck) is starting...");
        System.out.println("Heavy engine starting up...");
        System.out.println("Truck ready for transport!");
    }
    
    @Override
    public void stop() {
        isRunning = false;
        System.out.println(brand + " " + model + " (Truck) is stopping...");
    }
    
    public void displayInfo() {
        System.out.println("Vehicle Type: Truck");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Load Capacity: " + loadCapacity + " tons");
    }
    
    public static void main(String[] args) {
        System.out.println("=== METHOD OVERRIDE: VEHICLE START (TRUE RUNTIME POLYMORPHISM) ===\n");
        
        // Array of parent type containing different child objects
        Vehicle[] vehicles = {
            new Car("Honda", "Civic", 4),
            new Bike("Harley-Davidson", "Street 750", "Cruiser"),
            new Car("Toyota", "Camry", 4),
            new Bike("Yamaha", "YZF-R1", "Sport"),
            new Truck("Volvo", "FH16", 25)
        };
        
        System.out.println("--- Starting all vehicles in the fleet ---\n");
        
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("(" + (i + 1) + ") Starting Vehicle...");
            vehicles[i].start();
            System.out.println("Running Status: " + (vehicles[i].isRunning() ? "ON" : "OFF"));
            System.out.println();
        }
        
        System.out.println("=== STOPPING ALL VEHICLES ===\n");
        
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("(" + (i + 1) + ") Stopping Vehicle...");
            vehicles[i].stop();
            System.out.println("Running Status: " + (vehicles[i].isRunning() ? "ON" : "OFF"));
            System.out.println();
        }
        
        System.out.println("=== VEHICLE SUMMARY ===");
        System.out.println("Total Vehicles: " + vehicles.length);
        System.out.println("Cars: " + 2);
        System.out.println("Bikes: " + 2);
        System.out.println("Trucks: " + 1);
    }
}
