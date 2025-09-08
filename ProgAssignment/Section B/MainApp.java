/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.shopapp;

/**
 *
 * @author RC_Student_lab
 */
import java.util.ArrayList;
import java.util.Scanner;

public class MainApp {
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Product> products = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Shop Inventory Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product by Code");
            System.out.println("3. Restock Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Print Inventory Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = getIntInput();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> searchProduct();
                case 3 -> restockProduct();
                case 4 -> deleteProduct();
                case 5 -> printReport();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    private static void addProduct() {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter product code: ");
        String code = scanner.nextLine();
        System.out.print("Enter product price: ");
        double price = getDoubleInput();
        System.out.print("Enter initial stock quantity: ");
        int stock = getIntInput();

        products.add(new Product(name, code, price, stock));
        System.out.println("Product added!");
    }

    private static void searchProduct() {
        System.out.print("Enter product code to search: ");
        String code = scanner.nextLine();
        for (Product p : products) {
            if (p.getCode().equalsIgnoreCase(code)) {
                System.out.println(p);
                return;
            }
        }
        System.out.println("Product not found.");
    }

    private static void restockProduct() {
        System.out.print("Enter product code to restock: ");
        String code = scanner.nextLine();
        for (Product p : products) {
            if (p.getCode().equalsIgnoreCase(code)) {
                System.out.print("Enter restock quantity: ");
                int qty = getIntInput();
                p.restock(qty);
                System.out.println("Product restocked.");
                return;
            }
        }
        System.out.println("Product not found.");
    }

    private static void deleteProduct() {
        System.out.print("Enter product code to delete: ");
        String code = scanner.nextLine();
        products.removeIf(p -> p.getCode().equalsIgnoreCase(code));
        System.out.println("If product existed, it was deleted.");
    }

    private static void printReport() {
        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        System.out.println("\n--- Inventory Report ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    private static double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }
}

