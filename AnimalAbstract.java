// Abstract Animal class with sound() and eat() methods
abstract class Animal {
    abstract void sound();
    
    void eat() {
        System.out.println("Animal is eating...");
    }
}

class DogAnimal extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
}

class CatAnimal extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows: Meow! Meow!");
    }
}

public class AnimalAbstract {
    public static void main(String[] args) {
        System.out.println("=== Animal Abstract Class Example ===");
        
        Animal dog = new DogAnimal();
        Animal cat = new CatAnimal();
        
        dog.sound();
        dog.eat();
        
        System.out.println();
        
        cat.sound();
        cat.eat();
    }
}
