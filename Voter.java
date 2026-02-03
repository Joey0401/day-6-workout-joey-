public class Voter {
    private String name;
    private int age;
    private static final int VOTING_AGE = 18;
    
    public Voter(String name) {
        this.name = name;
        this.age = 0;
    }
    
    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Error: Age must be positive!");
            System.out.println("Attempted to set: " + age);
        } else {
            this.age = age;
            System.out.println("Age set successfully for " + name);
            System.out.println("Age: " + age + " years");
        }
    }
    
    public int getAge() {
        return age;
    }
    
    public boolean isEligible() {
        return age >= VOTING_AGE;
    }
    
    public void displayVotingStatus() {
        System.out.println("Voter Name: " + name);
        System.out.println("Age: " + age + " years");
        if (age < 0) {
            System.out.println("Status: Invalid Age");
        } else if (isEligible()) {
            System.out.println("Status: ELIGIBLE TO VOTE");
        } else {
            System.out.println("Status: NOT ELIGIBLE (Need " + (VOTING_AGE - age) + " more years)");
        }
    }
    
    public static void main(String[] args) {
        Voter voter1 = new Voter("Alice");
        Voter voter2 = new Voter("Bob");
        Voter voter3 = new Voter("Charlie");
        
        System.out.println("=== VOTING ELIGIBILITY SYSTEM ===\n");
        
        System.out.println("--- Voter 1: Set Age 25 ---");
        voter1.setAge(25);
        voter1.displayVotingStatus();
        
        System.out.println("\n--- Voter 2: Set Age 17 ---");
        voter2.setAge(17);
        voter2.displayVotingStatus();
        
        System.out.println("\n--- Voter 3: Set Age 18 (Exactly Voting Age) ---");
        voter3.setAge(18);
        voter3.displayVotingStatus();
        
        System.out.println("\n--- Voter 2: Update Age to 18 ---");
        voter2.setAge(18);
        voter2.displayVotingStatus();
        
        System.out.println("\n--- Voter 2: Check Eligibility ---");
        System.out.println("Is eligible: " + voter2.isEligible());
        
        System.out.println("\n--- Attempt Invalid Age (Negative) ---");
        voter1.setAge(-5);
        
        System.out.println("\n--- Set Age 16 ---");
        Voter voter4 = new Voter("David");
        voter4.setAge(16);
        voter4.displayVotingStatus();
        
        System.out.println("\n--- Set Age 50 ---");
        Voter voter5 = new Voter("Eve");
        voter5.setAge(50);
        voter5.displayVotingStatus();
    }
}
