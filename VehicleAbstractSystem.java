// Abstract Vehicle class with start() method
abstract class VehicleAbstract {
    protected String brand;
    
    VehicleAbstract(String brand) {
        this.brand = brand;
    }
    
    abstract void start();
    
    void stop() {
        System.out.println(brand + " has stopped.");
    }
}

class CarVehicle extends VehicleAbstract {
    CarVehicle(String brand) {
        super(brand);
    }
    
    @Override
    void start() {
        System.out.println(brand + " car engine started with key ignition.");
    }
}

class BikeVehicle extends VehicleAbstract {
    BikeVehicle(String brand) {
        super(brand);
    }
    
    @Override
    void start() {
        System.out.println(brand + " bike engine started by kick start.");
    }
}

public class VehicleAbstractSystem {
    public static void main(String[] args) {
        System.out.println("=== Vehicle Abstract Class Example ===\n");
        
        VehicleAbstract car = new CarVehicle("Toyota");
        VehicleAbstract bike = new BikeVehicle("Honda");
        
        car.start();
        car.stop();
        
        System.out.println();
        
        bike.start();
        bike.stop();
    }
}
