public class MobileBattery {
    private String brand;
    private int batteryLevel;
    
    public MobileBattery(String brand, int initialBattery) {
        this.brand = brand;
        this.batteryLevel = (initialBattery > 100) ? 100 : (initialBattery < 0) ? 0 : initialBattery;
    }
    
    public void charge(int amount) {
        if (amount <= 0) {
            System.out.println("Error: Charge amount must be positive!");
            return;
        }
        
        int newLevel = batteryLevel + amount;
        if (newLevel > 100) {
            batteryLevel = 100;
            System.out.println("Battery fully charged! Level: 100%");
        } else {
            batteryLevel = newLevel;
            System.out.println("Charged by " + amount + "%. Current battery: " + batteryLevel + "%");
        }
    }
    
    public void use(int amount) {
        if (amount <= 0) {
            System.out.println("Error: Usage amount must be positive!");
            return;
        }
        
        if (amount > batteryLevel) {
            System.out.println("Error: Not enough battery!");
            System.out.println("Current battery: " + batteryLevel + "%");
            System.out.println("Requested usage: " + amount + "%");
            return;
        }
        
        batteryLevel -= amount;
        System.out.println("Used " + amount + "%. Current battery: " + batteryLevel + "%");
    }
    
    public int getBatteryLevel() {
        return batteryLevel;
    }
    
    public void displayStatus() {
        System.out.println("Mobile: " + brand);
        System.out.println("Battery Level: " + batteryLevel + "%");
    }
    
    public static void main(String[] args) {
        MobileBattery mobile = new MobileBattery("Samsung", 60);
        
        System.out.println("=== MOBILE BATTERY PROTECTION ===\n");
        
        System.out.println("--- Initial Status ---");
        mobile.displayStatus();
        
        System.out.println("\n--- Charge by 20% ---");
        mobile.charge(20);
        
        System.out.println("\n--- Use 30% ---");
        mobile.use(30);
        
        System.out.println("\n--- Charge by 50% (Will cap at 100) ---");
        mobile.charge(50);
        
        System.out.println("\n--- Try to use more than available ---");
        mobile.use(150);
        
        System.out.println("\n--- Use 50% ---");
        mobile.use(50);
        
        System.out.println("\n--- Charge by 60% ---");
        mobile.charge(60);
        
        System.out.println("\n--- Final Status ---");
        System.out.println("Battery Level: " + mobile.getBatteryLevel() + "%");
    }
}
