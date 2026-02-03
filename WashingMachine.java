// Appliance class - Parent class
class Appliance {
    private String brand;
    private double powerRating; // in Watts
    private boolean isPoweredOn;
    
    public Appliance(String brand, double powerRating) {
        this.brand = brand;
        this.powerRating = powerRating;
        this.isPoweredOn = false;
    }
    
    public void turnOn() {
        isPoweredOn = true;
        System.out.println(brand + " appliance is turning ON...");
        System.out.println("Power Rating: " + powerRating + "W");
    }
    
    public void turnOff() {
        isPoweredOn = false;
        System.out.println(brand + " appliance is turning OFF...");
    }
    
    public boolean isPoweredOn() {
        return isPoweredOn;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public double getPowerRating() {
        return powerRating;
    }
    
    public void displayApplianceInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Power Rating: " + powerRating + "W");
        System.out.println("Status: " + (isPoweredOn ? "ON" : "OFF"));
    }
}

// WashingMachine class - Child class extending Appliance
public class WashingMachine extends Appliance {
    private int capacity; // in kg
    private String washMode;
    
    public WashingMachine(String brand, double powerRating, int capacity) {
        super(brand, powerRating);
        this.capacity = capacity;
        this.washMode = "Normal";
    }
    
    public void washClothes() {
        if (isPoweredOn()) {
            System.out.println(getBrand() + " washing machine is washing clothes...");
            System.out.println("Wash Mode: " + washMode);
            System.out.println("Capacity: " + capacity + "kg");
            System.out.println("Washing in progress... (estimated 45 minutes)");
        } else {
            System.out.println("Error: Please turn on the washing machine first!");
        }
    }
    
    public void setWashMode(String mode) {
        this.washMode = mode;
        System.out.println("Wash mode set to: " + mode);
    }
    
    public void rinse() {
        if (isPoweredOn()) {
            System.out.println("Rinsing clothes...");
        }
    }
    
    public void spin() {
        if (isPoweredOn()) {
            System.out.println("Spinning clothes to dry...");
        }
    }
    
    public void displayWashingMachineInfo() {
        System.out.println("=== WASHING MACHINE ===");
        displayApplianceInfo();
        System.out.println("Capacity: " + capacity + "kg");
        System.out.println("Current Wash Mode: " + washMode);
    }
    
    public static void main(String[] args) {
        System.out.println("=== PRACTICAL IS-A RELATIONSHIP: APPLIANCE SYSTEM ===\n");
        
        WashingMachine washer = new WashingMachine("LG", 2000, 8);
        
        System.out.println("--- Initial Status ---");
        washer.displayWashingMachineInfo();
        
        System.out.println("\n--- Calling Parent Method: turnOn() ---");
        washer.turnOn();
        
        System.out.println("\n--- Set Wash Mode ---");
        washer.setWashMode("Delicate");
        
        System.out.println("\n--- Calling Child Method: washClothes() ---");
        washer.washClothes();
        
        System.out.println("\n--- Rinse and Spin ---");
        washer.rinse();
        washer.spin();
        
        System.out.println("\n--- Another Washing Machine ---");
        WashingMachine washer2 = new WashingMachine("Samsung", 2500, 10);
        washer2.displayWashingMachineInfo();
        
        System.out.println("\n--- Turn On and Wash ---");
        washer2.turnOn();
        washer2.setWashMode("Heavy Duty");
        washer2.washClothes();
        
        System.out.println("\n--- Turn Off First Washer ---");
        washer.turnOff();
        
        System.out.println("\n--- Try to Wash When Off ---");
        washer.washClothes();
    }
}
