public class Book {
    private String title;
    private boolean isAvailable;
    
    public Book(String title) {
        this.title = title;
        this.isAvailable = true;
    }
    
    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book borrowed successfully!");
            System.out.println("Title: " + title);
        } else {
            System.out.println("Error: Book is already borrowed!");
            System.out.println("Title: " + title);
        }
    }
    
    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Book returned successfully!");
            System.out.println("Title: " + title);
        } else {
            System.out.println("Error: Book was not borrowed!");
            System.out.println("Title: " + title);
        }
    }
    
    public boolean isBookAvailable() {
        return isAvailable;
    }
    
    public void displayBookStatus() {
        System.out.println("Title: " + title);
        System.out.println("Status: " + (isAvailable ? "Available" : "Borrowed"));
    }
    
    public static void main(String[] args) {
        Book book = new Book("Java Programming");
        
        System.out.println("=== BOOK BORROWING SYSTEM ===\n");
        
        System.out.println("--- Initial Status ---");
        book.displayBookStatus();
        
        System.out.println("\n--- Borrow Book ---");
        book.borrowBook();
        book.displayBookStatus();
        
        System.out.println("\n--- Attempt to Borrow Again (Should Fail) ---");
        book.borrowBook();
        
        System.out.println("\n--- Return Book ---");
        book.returnBook();
        book.displayBookStatus();
        
        System.out.println("\n--- Attempt to Return Again (Should Fail) ---");
        book.returnBook();
        
        System.out.println("\n--- Borrow Again ---");
        book.borrowBook();
        
        System.out.println("\n--- Final Status ---");
        book.displayBookStatus();
    }
}
