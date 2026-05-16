package com.calculator;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        // Scanner will handle reading inputs from the system console
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("    Welcome to the Production Calc App   ");
        System.out.println("=========================================");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add numbers");
            System.out.println("2. Subtract numbers");
            System.out.println("3. Multiply numbers");
            System.out.println("4. Divide numbers");
            System.out.println("5. Quit / Exit");
            System.out.print("Please enter your choice (1-5): ");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid entry. Please enter a valid number.");
                scanner.next(); // Clear out the invalid input token from the scanner buffer
                continue;
            }

            // Route processing based on user choice
            switch (choice) {
                case 1:
                    executeAddition(scanner, calculator);
                    break;
                case 2:
                    executeSubtraction(scanner, calculator);
                    break;
                case 3:
                    executeMultiplication(scanner, calculator);
                    break;
                case 4:
                    executeDivision(scanner, calculator);
                    break;
                case 5:
                    System.out.println("Thank you for using the Calculator App. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection. Please choose an option between 1 and 5.");
            }
        }
        scanner.close();
    }

    private static void executeAddition(Scanner scanner, Calculator calculator) {
        try {
            System.out.print("Enter first integer: ");
            int a = scanner.nextInt();
            System.out.print("Enter second integer: ");
            int b = scanner.nextInt();
            int result = calculator.add(a, b);
            System.out.println("Result -> " + a + " + " + b + " = " + result);
        } catch (InputMismatchException e) {
            System.out.println("Error: Math inputs for addition must be valid integers.");
            scanner.next(); // Clear buffer
        }
    }

    private static void executeSubtraction(Scanner scanner, Calculator calculator) {
        try {
            System.out.print("Enter first integer: ");
            int a = scanner.nextInt();
            System.out.print("Enter second integer: ");
            int b = scanner.nextInt();
            int result = calculator.subtract(a, b);
            System.out.println("Result -> " + a + " - " + b + " = " + result);
        } catch (InputMismatchException e) {
            System.out.println("Error: Math inputs for subtraction must be valid integers.");
            scanner.next(); // Clear buffer
        }
    }

    private static void executeMultiplication(Scanner scanner, Calculator calculator) {
        try {
            System.out.print("Enter first integer: ");
            int a = scanner.nextInt();
            System.out.print("Enter second integer: ");
            int b = scanner.nextInt();
            int result = calculator.multiply(a, b);
            System.out.println("Result -> " + a + " * " + b + " = " + result);
        } catch (InputMismatchException e) {
            System.out.println("Error: Math inputs for multiplication must be valid integers.");
            scanner.next(); // Clear buffer
        }
    }

    private static void executeDivision(Scanner scanner, Calculator calculator) {
        try {
            System.out.print("Enter dividend (decimal/number): ");
            double a = scanner.nextDouble();
            System.out.print("Enter divisor (decimal/number): ");
            double b = scanner.nextDouble();
            
            double result = calculator.divide(a, b);
            System.out.println("Result -> " + a + " / " + b + " = " + result);
        } catch (InputMismatchException e) {
            System.out.println("Error: Inputs must be numerical values.");
            scanner.next(); // Clear buffer
        } catch (IllegalArgumentException e) {
            // This catches the explicit custom error thrown by your Calculator class!
            System.out.println("Error: " + e.getMessage());
        }
    }
}
