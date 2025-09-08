package com.mycompany.series;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Student_lab
 */
 import java.util.HashMap;
import java.util.Scanner;

public class MainApp {
    
    private static Scanner scanner = new Scanner(System.in);
    private static HashMap<Integer, Series> seriesCollection = new HashMap<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series details.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report.");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter choice: ");
            choice = getIntInput();

            switch (choice) {
                case 1: captureSeries(); break;
                case 2: searchSeries(); break;
                case 3: updateSeries(); break;
                case 4: deleteSeries(); break;
                case 5: printReport(); break;
                case 6: System.out.println("Exiting application..."); break;
                default: System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 6);
    }

    private static void captureSeries() {
        System.out.print("Enter the series id: ");
        int id = getIntInput();

        if (seriesCollection.containsKey(id)) {
            System.out.println("Series with this ID already exists!");
            return;
        }

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        int age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Only numbers allowed.");
                scanner.next();
                continue;
            }
            age = scanner.nextInt();
            scanner.nextLine();
            if (age < 2 || age > 18) {
                System.out.println("You have entered an incorrect series age!!");
            } else {
                break;
            }
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        int episodes = getIntInput();

        seriesCollection.put(id, new Series(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }

    private static void searchSeries() {
        System.out.print("Enter the series id to search: ");
        int id = getIntInput();

        Series s = seriesCollection.get(id);
        if (s == null) {
            System.out.println("Series with Series Id: " + id + " was not found");
        } else {
            System.out.println(s);
        }
    }

    private static void updateSeries() {
        System.out.print("Enter the series id to update: ");
        int id = getIntInput();

        Series s = seriesCollection.get(id);
        if (s == null) {
            System.out.println("Series not found!");
            return;
        }

        System.out.print("Enter the new series name: ");
        String name = scanner.nextLine();

        int age;
        while (true) {
            System.out.print("Enter the new age restriction: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Only numbers allowed.");
                scanner.next();
                continue;
            }
            age = scanner.nextInt();
            scanner.nextLine();
            if (age < 2 || age > 18) {
                System.out.println("You have entered an incorrect series age!!");
            } else {
                break;
            }
        }

        System.out.print("Enter the new number of episodes: ");
        int episodes = getIntInput();

        s.setSeriesName(name);
        s.setAgeRestriction(age);
        s.setNumberOfEpisodes(episodes);

        System.out.println("Series updated successfully!");
    }

    private static void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        int id = getIntInput();

        if (!seriesCollection.containsKey(id)) {
            System.out.println("Series not found!");
            return;
        }

        System.out.print("Are you sure you want to delete this series? (Y/N): ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("Y")) {
            seriesCollection.remove(id);
            System.out.println("Series deleted successfully.");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private static void printReport() {
        if (seriesCollection.isEmpty()) {
            System.out.println("No series data available.");
            return;
        }

        System.out.println("Series Report - 2025");
        int counter = 1;
        for (Series s : seriesCollection.values()) {
            System.out.println("Series " + counter++);
            System.out.println(s);
        }
    }

    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            scanner.next();
        }
        int num = scanner.nextInt();
        scanner.nextLine();
        return num;
    }
}

