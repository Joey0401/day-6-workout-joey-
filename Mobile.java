public class Mobile {
    private String brand;
    private int batteryPercentage;
    
    public Mobile(String brand, int initialBattery) {
        this.brand = brand;
        this.batteryPercentage = (initialBattery > 100) ? 100 : (initialBattery < 0) ? 0 : initialBattery;
    }
    
    public void charge(int percent) {
        if (percent < 0) {
            System.out.println("Invalid charge amount! Please enter a positive value.");
            return;
        }
        
        int newBattery = batteryPercentage + percent;
        if (newBattery > 100) {
            batteryPercentage = 100;
            System.out.println("Battery is now fully charged at 100%");
        } else {
            batteryPercentage = newBattery;
            System.out.println("Charged by " + percent + "%. Current battery: " + batteryPercentage + "%");
        }
    }
    
    public void useBattery(int percent) {
        if (percent < 0) {
            System.out.println("Invalid usage amount! Please enter a positive value.");
            return;
        }
        
        if (percent > batteryPercentage) {
            System.out.println("Not enough battery! Current battery: " + batteryPercentage + "%");
            System.out.println("Requested usage: " + percent + "%");
            return;
        }
        
        batteryPercentage -= percent;
        System.out.println("Used " + percent + "%. Current battery: " + batteryPercentage + "%");
    }
    
    public void displayBatteryStatus() {
        System.out.println("Mobile Brand: " + brand);
        System.out.println("Battery Percentage: " + batteryPercentage + "%");
    }
    
    public static void main(String[] args) {
        Mobile mobile = new Mobile("Samsung", 50);
        
        System.out.println("=== MOBILE BATTERY MANAGEMENT ===\n");
        
        System.out.println("--- Initial Status ---");
        mobile.displayBatteryStatus();
        
        System.out.println("\n--- Charge by 30% ---");
        mobile.charge(30);
        
        System.out.println("\n--- Use Battery 20% ---");
        mobile.useBattery(20);
        
        System.out.println("\n--- Charge by 50% (Will cap at 100) ---");
        mobile.charge(50);
        
        System.out.println("\n--- Final Status ---");
        mobile.displayBatteryStatus();
        
        System.out.println("\n--- Try to use more battery than available ---");
        mobile.useBattery(90);
        
        System.out.println("\n--- Use 60% ---");
        mobile.useBattery(60);
        
        System.out.println("\n--- Final Status ---");
        mobile.displayBatteryStatus();
        
        System.out.println("\n--- Try invalid charge ---");
        mobile.charge(-10);
    }
}
