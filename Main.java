package PACKAGE_NAME;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;                         // how many products are stored so far
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    if(count >= 10) {
                        System.out.println("Inventory is full");
                        break;
                    } 
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    if (price <= 0 || quantity < 0) {
                        System.out.println("Invalid price or quantity");
                    } else {
                        products[count] = new Product(name, price, quantity);
                        count++;
                        System.out.println("Product Added");   
                    }
                    break;
                case 2:
                    if(count == 0) {
                        System.out.println("No Products to display");
                    } else {
                        for(int i = 0; i < count; i++) {
                            products[i].display(i+1);
                        }
                    }
                    break;
                case 3:
                    if(count == 0) {
                        System.out.println("No Products to display");
                    } else {
                        double total = 0;
                        for(int i = 0; i < count; i++) {
                            total += products[i].stockValue();
                        }
                        System.out.println("Total stock value: Rs " + total);
                    }
                    break;
                case 4:
                    if(count == 0) {
                        System.out.println("No Products to display");
                    } else {
                        double totalVal = 0;
                        for(int i = 0; i < count; i++) {
                            totalVal += products[i].price;
                        }
                        double avg = totalVal/count;
                        System.out.println("Average Price: Rs " + avg);
                        System.out.println("Rounded down: "+ (int) avg);
                    }
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();
                    if(num <= 0 || num > count || extra < 1) {
                        System.out.println("Invalid Input");
                    } else {
                        products[num - 1].quantity += extra;
                        System.out.println("Product Restocked");   
                    }
                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if(count >= 10) {
                        System.out.println("Inventory is Full");
                    } else if(n <= 0 || n > count) {
                        System.out.println("Invalid Input");
                    } else {
                        Product cProduct = new Product(products[n-1]);
                        cProduct.name += " (copy)";
                        
                        products[count] = cProduct;
                        count++;
                        System.out.println("Product copied");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }
}