public class Temperature {
    private double celsius;
    private static final double ABSOLUTE_ZERO = -273.15;
    
    public Temperature() {
        this.celsius = 0;
    }
    
    public void setCelsius(double value) {
        if (value < ABSOLUTE_ZERO) {
            System.out.println("Error: Temperature cannot be below absolute zero (-273.15°C)!");
            System.out.println("Attempted to set: " + value + "°C");
        } else {
            this.celsius = value;
            System.out.println("Temperature set successfully!");
            System.out.println("Current temperature: " + celsius + "°C");
        }
    }
    
    public double getCelsius() {
        return celsius;
    }
    
    public double getFahrenheit() {
        return (celsius * 9/5) + 32;
    }
    
    public double getKelvin() {
        return celsius + 273.15;
    }
    
    public void displayTemperature() {
        System.out.println("Celsius: " + celsius + "°C");
        System.out.println("Fahrenheit: " + getFahrenheit() + "°F");
        System.out.println("Kelvin: " + getKelvin() + "K");
    }
    
    public static void main(String[] args) {
        Temperature temp = new Temperature();
        
        System.out.println("=== TEMPERATURE SAFETY SYSTEM ===\n");
        
        System.out.println("--- Initial Temperature ---");
        temp.displayTemperature();
        
        System.out.println("\n--- Set Room Temperature (25°C) ---");
        temp.setCelsius(25);
        temp.displayTemperature();
        
        System.out.println("\n--- Set Freezing Point (0°C) ---");
        temp.setCelsius(0);
        temp.displayTemperature();
        
        System.out.println("\n--- Set Very Cold (-50°C) ---");
        temp.setCelsius(-50);
        temp.displayTemperature();
        
        System.out.println("\n--- Attempt Invalid Temperature (-300°C) ---");
        temp.setCelsius(-300);
        
        System.out.println("\n--- Set Absolute Zero (-273.15°C) ---");
        temp.setCelsius(-273.15);
        System.out.println("Current temperature: " + temp.getCelsius() + "°C");
        System.out.println("Kelvin: " + temp.getKelvin() + "K");
        
        System.out.println("\n--- Attempt Below Absolute Zero (-273.16°C) ---");
        temp.setCelsius(-273.16);
        
        System.out.println("\n--- Set High Temperature (100°C) ---");
        temp.setCelsius(100);
        temp.displayTemperature();
    }
}
