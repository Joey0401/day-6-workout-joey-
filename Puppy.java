// Animal class - Grandparent class
class Animal {
    private String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void eat() {
        System.out.println(name + " is eating...");
    }
    
    public String getName() {
        return name;
    }
}

// Dog class - Parent class extending Animal
class Dog extends Animal {
    private String breed;
    
    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }
    
    public void bark() {
        System.out.println(getName() + " (" + breed + ") is barking: Woof! Woof!");
    }
    
    public String getBreed() {
        return breed;
    }
}

// Puppy class - Child class extending Dog
public class Puppy extends Dog {
    private int ageInMonths;
    
    public Puppy(String name, String breed, int ageInMonths) {
        super(name, breed);
        this.ageInMonths = ageInMonths;
    }
    
    public void weep() {
        System.out.println(getName() + " is weeping: Whimper! Whimper!");
    }
    
    public void displayInfo() {
        System.out.println("=== PUPPY INFO ===");
        System.out.println("Name: " + getName());
        System.out.println("Breed: " + getBreed());
        System.out.println("Age: " + ageInMonths + " months");
    }
    
    public static void main(String[] args) {
        Puppy puppy = new Puppy("Max", "Golden Retriever", 3);
        
        System.out.println("=== DEMONSTRATING MULTILEVEL INHERITANCE ===\n");
        
        puppy.displayInfo();
        
        System.out.println("\n--- Calling Methods from All Levels ---");
        puppy.eat();      // From Animal class
        puppy.bark();     // From Dog class
        puppy.weep();     // From Puppy class
        
        System.out.println("\n=== ANOTHER PUPPY ===");
        Puppy puppy2 = new Puppy("Buddy", "Labrador", 5);
        puppy2.displayInfo();
        
        System.out.println("\n--- All Methods ---");
        puppy2.eat();
        puppy2.bark();
        puppy2.weep();
    }
}
