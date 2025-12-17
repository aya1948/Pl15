package utils;

import java.util.Scanner;

public class Validator {
    private static Scanner scanner = new Scanner(System.in);
    
    public static int getIntInput(String message, int min, int max) {
        int choice = -1;
        while (true) {
            try {
                System.out.print(message);
                choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
    
    public static String getStringInput(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
    
    public static String getStringInput(String message, int minLength) {
        while (true) {
            String input = getStringInput(message);
            if (input.length() >= minLength) {
                return input;
            }
            System.out.println("Input must be at least " + minLength + " characters.");
        }
    }
    
    public static double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}