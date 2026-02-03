// ElectronicDevice class - Parent class
class ElectronicDevice {
    private String brand;
    private boolean isPoweredOn;
    
    public ElectronicDevice(String brand) {
        this.brand = brand;
        this.isPoweredOn = false;
    }
    
    public void powerOn() {
        isPoweredOn = true;
        System.out.println(brand + " is turning on...");
    }
    
    public void powerOff() {
        isPoweredOn = false;
        System.out.println(brand + " is turning off...");
    }
    
    public boolean isPoweredOn() {
        return isPoweredOn;
    }
    
    public String getBrand() {
        return brand;
    }
}

// Laptop class - Child class extending ElectronicDevice
public class Laptop extends ElectronicDevice {
    private int ramSize; // in GB
    
    public Laptop(String brand, int ramSize) {
        super(brand);
        this.ramSize = ramSize;
    }
    
    public void performTasks() {
        if (isPoweredOn()) {
            System.out.println("Laptop " + getBrand() + " with " + ramSize + "GB RAM is running smoothly");
        } else {
            System.out.println("Cannot perform tasks. Laptop is powered off.");
        }
    }
    
    public void upgradeRam(int newRamSize) {
        ramSize = newRamSize;
        System.out.println("RAM upgraded to " + ramSize + "GB");
    }
    
    public void displayLaptopInfo() {
        System.out.println("=== LAPTOP INFO ===");
        System.out.println("Brand: " + getBrand());
        System.out.println("RAM: " + ramSize + "GB");
        System.out.println("Power Status: " + (isPoweredOn() ? "ON" : "OFF"));
    }
    
    public static void main(String[] args) {
        System.out.println("=== METHOD REUSE: PARENT AND CHILD METHODS ===\n");
        
        Laptop laptop = new Laptop("Dell", 8);
        
        System.out.println("--- Initial Status ---");
        laptop.displayLaptopInfo();
        
        System.out.println("\n--- Calling Parent Method: powerOn() ---");
        laptop.powerOn();
        laptop.displayLaptopInfo();
        
        System.out.println("\n--- Calling Child Method: performTasks() ---");
        laptop.performTasks();
        
        System.out.println("\n--- Upgrade RAM (Child-specific) ---");
        laptop.upgradeRam(16);
        laptop.performTasks();
        
        System.out.println("\n--- Another Laptop ---");
        Laptop laptop2 = new Laptop("HP", 4);
        laptop2.displayLaptopInfo();
        
        System.out.println("\n--- Power On and Perform Tasks ---");
        laptop2.powerOn();
        laptop2.performTasks();
        
        System.out.println("\n--- Calling Parent Method: powerOff() ---");
        laptop.powerOff();
        laptop.displayLaptopInfo();
        laptop.performTasks();
    }
}
