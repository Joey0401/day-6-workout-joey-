public class College {
    private String collegeName;
    private String location;
    
    public College(String collegeName, String location) {
        this.collegeName = collegeName;
        this.location = location;
    }
    
    public void displayDetails() {
        System.out.println("College Name: " + collegeName);
        System.out.println("Location: " + location);
    }
    
    public static void main(String[] args) {
        College college1 = new College("Stanford University", "California, USA");
        College college2 = new College("Harvard University", "Massachusetts, USA");
        College college3 = new College("MIT", "Cambridge, USA");
        
        System.out.println("=== COLLEGE INFORMATION ===\n");
        
        System.out.println("--- College 1 ---");
        college1.displayDetails();
        
        System.out.println("\n--- College 2 ---");
        college2.displayDetails();
        
        System.out.println("\n--- College 3 ---");
        college3.displayDetails();
    }
}
