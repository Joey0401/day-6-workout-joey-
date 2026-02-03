interface Remote {
    void turnOn();
    void turnOff();
}

class TV implements Remote {
    public void turnOn() {
        System.out.println("TV is turned ON");
    }
    public void turnOff() {
        System.out.println("TV is turned OFF");
    }
}

class AC implements Remote {
    public void turnOn() {
        System.out.println("AC is turned ON");
    }
    public void turnOff() {
        System.out.println("AC is turned OFF");
    }
}

public class RemoteDemo {
    public static void main(String[] args) {
        Remote r1 = new TV();
        Remote r2 = new AC();
        r1.turnOn();
        r1.turnOff();
        r2.turnOn();
        r2.turnOff();
    }
}