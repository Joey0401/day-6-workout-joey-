// Animal class - Parent class
class Animal {
    private String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void sound() {
        System.out.println(name + " makes a sound");
    }
    
    public String getName() {
        return name;
    }
}

// Dog class - Child class overriding sound()
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void sound() {
        System.out.println(getName() + " is barking: Woof! Woof!");
    }
}

// Cat class - Child class overriding sound()
public class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    
    @Override
    public void sound() {
        System.out.println(getName() + " is meowing: Meow! Meow!");
    }
    
    public static void main(String[] args) {
        System.out.println("=== METHOD OVERRIDE: ANIMAL SOUND (DYNAMIC METHOD DISPATCH) ===\n");
        
        // Using parent reference with child objects
        Animal animal1 = new Dog("Buddy");
        Animal animal2 = new Cat("Whiskers");
        Animal animal3 = new Animal("Generic Animal");
        
        System.out.println("--- Parent Reference to Dog ---");
        animal1.sound();
        
        System.out.println("\n--- Parent Reference to Cat ---");
        animal2.sound();
        
        System.out.println("\n--- Parent Reference to Animal ---");
        animal3.sound();
        
        System.out.println("\n--- Using Array of Parent Type ---");
        Animal[] animals = {
            new Dog("Max"),
            new Cat("Mittens"),
            new Dog("Rex"),
            new Cat("Luna")
        };
        
        System.out.println("--- Calling sound() on each animal ---");
        for (Animal animal : animals) {
            animal.sound();
        }
    }
}
