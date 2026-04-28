package com.restaurant.util;

import java.util.Scanner;

public class InputHelper {

    private static final Scanner sc = new Scanner(System.in);

    // 🔹 Read Integer
    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a valid number.");
            }
        }
    }

    // 🔹 Read Double
    public static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a valid decimal number.");
            }
        }
    }

    // 🔹 Read String
    public static String readString(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    // 🔹 Read Non-Empty String
    public static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine();

            if (!input.trim().isEmpty()) {
                return input;
            } else {
                System.out.println("❌ Input cannot be empty!");
            }
        }
    }

    // 🔹 Read Choice within Range
    public static int readChoice(String message, int min, int max) {
        while (true) {
            int choice = readInt(message);

            if (choice >= min && choice <= max) {
                return choice;
            } else {
                System.out.println("❌ Please enter a number between " + min + " and " + max);
            }
        }
    }

    // 🔹 Confirm Yes/No
    public static boolean confirm(String message) {
        while (true) {
            System.out.print(message + " (y/n): ");
            String input = sc.nextLine().toLowerCase();

            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                System.out.println("❌ Please enter 'y' or 'n'");
            }
        }
    }

    // 🔹 Pause execution
    public static void pause() {
        System.out.println("Press Enter to continue...");
        sc.nextLine();
    }

    // 🔹 Read positive integer only
    public static int readPositiveInt(String message) {
        while (true) {
            int value = readInt(message);

            if (value > 0) {
                return value;
            } else {
                System.out.println("❌ Please enter a positive number!");
            }
        }
    }

    // 🔹 Read phone number (basic validation)
    public static String readPhone(String message) {
        while (true) {
            System.out.print(message);
            String phone = sc.nextLine();

            if (phone.matches("\\d{10}")) {
                return phone;
            } else {
                System.out.println("❌ Enter valid 10-digit phone number!");
            }
        }
    }

    // 🔹 Close scanner (optional)
    public static void close() {
        sc.close();
    }
}
