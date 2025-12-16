package main;

import java.util.Scanner;

public class Helper {

    private static final Scanner scanner = new Scanner(System.in);

    // print empty lines in console - so it will show the menu in clean cnsole.
    public static void clear() {
        for (int i = 0; i < 2; i++) {
            System.out.println();
        }
    }

    // we will print same header always to stay consstant
    public static void header(String title) {
        System.out.println("========================================");
        System.out.println("        " + title);
        System.out.println("========================================");
    }

    // separator line print
    public static void separator() {
        System.out.println("----------------------------------------");
    }

    // presses Enterline print
    public static void pressEnter() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    // take string input
    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // input choice
    public static int readInt(String prompt, int min, int max) {
        int choice;

        while (true) {
            System.out.print(prompt);
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}