public class CarSpeed {
    private String model;
    private int speed;
    
    public CarSpeed(String model) {
        this.model = model;
        this.speed = 0;
    }
    
    public void setSpeed(int speed) {
        if (speed < 0 || speed > 200) {
            System.out.println("Error: Speed must be between 0 and 200 km/h!");
            System.out.println("Attempted to set: " + speed + " km/h");
        } else {
            this.speed = speed;
            System.out.println("Speed set successfully for " + model);
            System.out.println("Current speed: " + speed + " km/h");
        }
    }
    
    public int getSpeed() {
        return speed;
    }
    
    public String getModel() {
        return model;
    }
    
    public void displayCarInfo() {
        System.out.println("Car Model: " + model);
        System.out.println("Current Speed: " + speed + " km/h");
    }
    
    public void accelerate(int increment) {
        int newSpeed = speed + increment;
        if (newSpeed > 200) {
            System.out.println("Cannot accelerate! Speed would exceed 200 km/h.");
            System.out.println("Current speed: " + speed + " km/h");
        } else {
            speed = newSpeed;
            System.out.println("Accelerated by " + increment + " km/h");
            System.out.println("New speed: " + speed + " km/h");
        }
    }
    
    public void decelerate(int decrement) {
        int newSpeed = speed - decrement;
        if (newSpeed < 0) {
            System.out.println("Cannot decelerate! Speed would go below 0 km/h.");
            System.out.println("Current speed: " + speed + " km/h");
        } else {
            speed = newSpeed;
            System.out.println("Decelerated by " + decrement + " km/h");
            System.out.println("New speed: " + speed + " km/h");
        }
    }
    
    public static void main(String[] args) {
        CarSpeed car = new CarSpeed("Tesla Model 3");
        
        System.out.println("=== CAR SPEED MANAGEMENT ===\n");
        
        System.out.println("--- Initial Status ---");
        car.displayCarInfo();
        
        System.out.println("\n--- Set Valid Speed (50 km/h) ---");
        car.setSpeed(50);
        
        System.out.println("\n--- Set Valid Speed (150 km/h) ---");
        car.setSpeed(150);
        
        System.out.println("\n--- Attempt Invalid Speed (250 km/h) ---");
        car.setSpeed(250);
        
        System.out.println("\n--- Attempt Invalid Speed (-30 km/h) ---");
        car.setSpeed(-30);
        
        System.out.println("\n--- Set Speed to Maximum (200 km/h) ---");
        car.setSpeed(200);
        
        System.out.println("\n--- Set Speed to Minimum (0 km/h) ---");
        car.setSpeed(0);
        
        System.out.println("\n--- Set Valid Speed (80 km/h) ---");
        car.setSpeed(80);
        
        System.out.println("\n--- Accelerate by 50 km/h ---");
        car.accelerate(50);
        
        System.out.println("\n--- Decelerate by 30 km/h ---");
        car.decelerate(30);
        
        System.out.println("\n--- Attempt to Accelerate Beyond 200 km/h ---");
        car.accelerate(200);
        
        System.out.println("\n--- Final Status ---");
        car.displayCarInfo();
    }
}
