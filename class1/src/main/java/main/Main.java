package main;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static StringListManager manager;
    private static Scanner scanner;

    public static void main(String[] args) {
        manager = new StringListManager();
        scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== STRING LIST MANAGER ===");
            System.out.println("1. Add value");
            System.out.println("2. Display list");
            System.out.println("3. Search value");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        addValue();
                        break;
                    case 2:
                        manager.displayList();
                        break;
                    case 3:
                        searchValue();
                        break;
                    case 4:
                        System.out.println("Exiting program...");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice, plese try again ");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Plese enter a valid number");
                scanner.nextLine();
            }
        }
    }

    private static void addValue() {
        while (true) {
            System.out.println("Enter a value");
            String value = scanner.nextLine().trim();
            if (manager.addValue(value)) {
                System.out.println("Value '" + value + "' added successfully!");
                break;
            } else {
                System.out.println("Error: Value '" + value + "' already exists! Please enter a different value.");
            }
        }
    }

    private static void searchValue() {
        System.out.println("Enter a value to search");
        String value = scanner.nextLine().trim();
        if (manager.searchValue(value)) {
            System.out.println("Found");
        } else {
            System.out.println("Not found");
        }
    }

}