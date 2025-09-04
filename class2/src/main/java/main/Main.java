package main;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static StudentManager manager;
    private static  Scanner scanner;

    public static void main(String[] args) {
        manager = new StudentManager();
        scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add student");
            System.out.println("2. Display list");
            System.out.println("3. Search student");
            System.out.println("4. Display classification by xepLoai");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch(choice) {
                    case 1:
                        manager.addStudent();
                        break;
                    case 2:
                        manager.displayAllStudent();
                        break;
                    case 3:
                        manager.searchStudent();
                        break;
                    case 4:
                        manager.displayClassification();
                        break;
                    case 5:
                        System.out.println("Exiting program...");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid number, must be from 1-5.");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Error, please enter a valid number");
                scanner.nextLine();
            }
        }
    }
}