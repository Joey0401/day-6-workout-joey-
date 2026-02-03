public class Product {
    private String name;
    private double price;
    private int stock;
    
    public Product(String name) {
        this.name = name;
        this.price = 0;
        this.stock = 0;
    }
    
    public void setPrice(double price) {
        if (price <= 0) {
            System.out.println("Error: Price must be positive!");
            System.out.println("Attempted to set: $" + price);
        } else {
            this.price = price;
            System.out.println("Price set successfully for " + name);
            System.out.println("New price: $" + price);
        }
    }
    
    public void setStock(int stock) {
        if (stock < 0) {
            System.out.println("Error: Stock cannot be negative!");
            System.out.println("Attempted to set: " + stock);
        } else {
            this.stock = stock;
            System.out.println("Stock set successfully for " + name);
            System.out.println("New stock: " + stock + " units");
        }
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getStock() {
        return stock;
    }
    
    public void displayProductInfo() {
        System.out.println("Product Name: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Stock: " + stock + " units");
    }
    
    public static void main(String[] args) {
        Product product1 = new Product("Laptop");
        Product product2 = new Product("Mouse");
        
        System.out.println("=== PRODUCT PRICE AND STOCK VALIDATION ===\n");
        
        System.out.println("--- Product 1: Set Valid Price and Stock ---");
        product1.setPrice(999.99);
        product1.setStock(50);
        product1.displayProductInfo();
        
        System.out.println("\n--- Product 1: Attempt Invalid Price (Negative) ---");
        product1.setPrice(-100);
        
        System.out.println("\n--- Product 1: Attempt Invalid Price (Zero) ---");
        product1.setPrice(0);
        
        System.out.println("\n--- Product 2: Set Valid Price and Stock ---");
        product2.setPrice(25.50);
        product2.setStock(200);
        product2.displayProductInfo();
        
        System.out.println("\n--- Product 2: Attempt Invalid Stock (Negative) ---");
        product2.setStock(-10);
        
        System.out.println("\n--- Product 2: Set Valid Stock to Zero ---");
        product2.setStock(0);
        System.out.println("Current stock: " + product2.getStock() + " units");
        
        System.out.println("\n--- Product 2: Update Stock to 150 ---");
        product2.setStock(150);
        product2.displayProductInfo();
        
        System.out.println("\n--- Product 1: Update Price ---");
        product1.setPrice(899.99);
        System.out.println("Current price: $" + product1.getPrice());
    }
}
