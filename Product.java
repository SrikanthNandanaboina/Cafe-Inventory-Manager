package PACKAGE_NAME;

public class Product {
    static int totalProducts = 0;   // static variable: one copy shared by all products
    String name;                    // instance variables: each product has its own
    double price;
    int quantity;
    // 1. No-argument constructor: sets default values
    Product() {
        name = "Unknown";
        price = 0;
        quantity = 0;
        totalProducts++;
    }
    // 2. Parameterized constructor
    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        totalProducts++;
    }
    // 3. Copy constructor
    Product(Product other) {
        this.name = other.name;
        this.price = other.price;
        this.quantity = other.quantity;
        totalProducts++;
    }
    // price * quantity (the int quantity is widened to double automatically)
    double stockValue() {
        return price * quantity;
    }
    void display(int idx) {
        System.out.println(idx +": "+ name +" | Rs "+ price +" | qty "+ quantity);
    }
    
    public static void main(String[] args) {
       Product p1 = new Product("Tea", 10.5, 5);
       Product p2 = new Product(p1);
       p2.name = "Coffee";
       
       System.out.println(totalProducts);
    }
}