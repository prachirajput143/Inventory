package com.mycompany.simpleinventory;

import java.util.HashMap;
import java.util.Scanner;

public class SimpleInventory {

    public static void main(String[] args) {
        HashMap<String, Integer> data = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Product");
            System.out.println("2. Update Product Quantity");
            System.out.println("3. Remove Product");
            System.out.println("4. View All Products");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter product name to add: ");
                String nameAdd = sc.nextLine();
                
                if (data.containsKey(nameAdd)) {
                    System.out.println("Product already exists");
                } else {
                    System.out.print("Enter quantity: ");
                    int qtyAdd = sc.nextInt();
                    sc.nextLine();
                    data.put(nameAdd, qtyAdd);
                    System.out.println("Product added successfully.");
                }
            } else if (choice == 2) {
                System.out.print("Enter product name to update: ");
                String nameUpdate = sc.nextLine();
                
                if (data.containsKey(nameUpdate)) {
                    System.
                            out.print("Enter new quantity: ");
                    int qtyUpdate = sc.nextInt();
                    sc.nextLine();
                    data.put(nameUpdate, qtyUpdate);
                    System.out.println("Quantity updated successfully");
                    
                } else {
                    System.out.println("Product not found");
                }
            } else if (choice == 3) {
                System.out.print("Enter product name to remove: ");
                String nameRemove = sc.nextLine();
                
                if (data.remove(nameRemove) != null) {
                    System.out.println("Product removed successfully");
                } else {
                    System.out.println("Product not found");
                }
            } else if (choice == 4) {
                if (data.isEmpty()) {
                    System.out.println("Inventory is empty");
                } else {
                    System.out.println("Current inventory:");
                    for (String product : data.keySet()) {
                        System.out.println(product + " - Quantity: " + data.get(product));
                    }
                }
            } else if (choice == 5) {
                System.out.println("Exit");
            } else {
                System.out.println("Invalid choice");
            }
        } while (choice != 5);

        sc.close();
    }
}
